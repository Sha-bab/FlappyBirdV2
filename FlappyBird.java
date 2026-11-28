import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

/**
 * Flappy bird - Week 2
 * The game starts and runs: background, bird, pipes, score,
 * game loop, collision detection and a game over screen.
 */
public class FlappyBird extends JPanel implements ActionListener, KeyListener {

    // ---------------------------------------------------------------
    // Constants
    // ---------------------------------------------------------------
    static final int BOARD_W = 360;
    static final int BOARD_H = 640;
    static final int PIPE_W = 64;
    static final int PIPE_H = 512;

    // Fixed values for now (Week 4 will turn these into Soft / Hard levels)
    static final int PIPE_SPEED = 3; // pixels the pipes move left each frame
    static final int GAP = 190; // vertical opening between top and bottom pipe
    static final double GRAVITY = 0.55; // added to the bird's vertical speed each frame
    static final double JUMP_SPEED = -7.5; // vertical speed right after a flap (negative = up)
    static final int SPACING = 300; // horizontal distance between pipe pairs

    // ---------------------------------------------------------------
    // Images
    // ---------------------------------------------------------------
    Image backgroundImg, birdImg, topPipeImg, bottomPipeImg;

    // ---------------------------------------------------------------
    // Inner classes
    // ---------------------------------------------------------------
    class Bird {
        int x = BOARD_W / 8;
        int y = BOARD_H / 2;
        int width = 34;
        int height = 24;
        double vy = 0;

        // hitbox is a bit smaller than the picture so collisions feel fair
        Rectangle hitbox() {
            return new Rectangle(x + 3, y + 3, width - 6, height - 6);
        }
    }

    // one object holds BOTH pipes of a pair (top + bottom)
    class PipePair {
        int x = BOARD_W;
        int gapTop; // y where the opening starts
        boolean passed = false;

        PipePair(int gapTop) {
            this.gapTop = gapTop;
        }

        Rectangle topRect() {
            return new Rectangle(x, gapTop - PIPE_H, PIPE_W, PIPE_H);
        }

        Rectangle bottomRect() {
            return new Rectangle(x, gapTop + GAP, PIPE_W, PIPE_H);
        }
    }

    // ---------------------------------------------------------------
    // Game data
    // ---------------------------------------------------------------
    Bird bird = new Bird();
    ArrayList<PipePair> pipes = new ArrayList<>();
    Random random = new Random();
    Timer gameLoop;

    int score = 0;
    boolean gameOver = false;

    // ---------------------------------------------------------------
    // Setup
    // ---------------------------------------------------------------
    FlappyBird() {
        setPreferredSize(new Dimension(BOARD_W, BOARD_H));
        setFocusable(true);
        addKeyListener(this);

        loadImages();

        gameLoop = new Timer(1000 / 60, this); // 60 frames per second
        gameLoop.start();
    }

    Image loadImage(String name) {
        java.net.URL url = getClass().getResource(name);
        if (url == null) {
            System.out.println("Image not found: " + name);
            return null;
        }
        return new ImageIcon(url).getImage();
    }

    void loadImages() {
        backgroundImg = loadImage("flappybirdbg.png");
        birdImg = loadImage("flappybird.png");
        topPipeImg = loadImage("toppipe.png");
        bottomPipeImg = loadImage("bottompipe.png");
    }

    // ---------------------------------------------------------------
    // Restart
    // ---------------------------------------------------------------
    void restart() {
        bird.y = BOARD_H / 2;
        bird.vy = 0;
        pipes.clear();
        score = 0;
        gameOver = false;
    }

    // ---------------------------------------------------------------
    // Game logic (runs once per frame while the game is not over)
    // ---------------------------------------------------------------
    void spawnPipePair() {
        int minTop = 60;
        int maxTop = BOARD_H - GAP - 60;
        int gapTop = minTop + random.nextInt(maxTop - minTop + 1);
        pipes.add(new PipePair(gapTop));
    }

    void update() {
        // bird physics
        bird.vy += GRAVITY;
        bird.y += (int) Math.round(bird.vy);
        if (bird.y < 0) {
            bird.y = 0;
            bird.vy = 0;
        } // ceiling

        // create a new pipe pair when the last one has moved far enough
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x <= BOARD_W - SPACING) {
            spawnPipePair();
        }

        // move pipes, score, collisions
        Rectangle box = bird.hitbox();
        for (PipePair p : pipes) {
            p.x -= PIPE_SPEED;

            if (!p.passed && p.x + PIPE_W < bird.x) {
                p.passed = true;
                score++;
            }
            if (box.intersects(p.topRect()) || box.intersects(p.bottomRect())) {
                gameOver = true;
                return;
            }
        }
        pipes.removeIf(p -> p.x + PIPE_W < 0); // forget pipes that left the screen

        // floor
        if (bird.y + bird.height > BOARD_H) {
            gameOver = true;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) { // called 60 times per second
        if (!gameOver) {
            update();
        }
        repaint();
    }

    // ---------------------------------------------------------------
    // Keyboard
    // ---------------------------------------------------------------
    @Override
    public void keyPressed(KeyEvent e) {
        int k = e.getKeyCode();

        if (!gameOver) {
            if (k == KeyEvent.VK_SPACE) {
                bird.vy = JUMP_SPEED; // flap
            }
        } else {
            if (k == KeyEvent.VK_R || k == KeyEvent.VK_SPACE) {
                restart();
            }
        }
        if (k == KeyEvent.VK_ESCAPE) {
            System.exit(0); // quit
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    // ---------------------------------------------------------------
    // Drawing
    // ---------------------------------------------------------------
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // background
        if (backgroundImg != null) {
            g2.drawImage(backgroundImg, 0, 0, BOARD_W, BOARD_H, null);
        } else {
            g2.setColor(new Color(112, 197, 206)); // sky blue fallback
            g2.fillRect(0, 0, BOARD_W, BOARD_H);
        }

        // pipes
        for (PipePair p : pipes) {
            g2.drawImage(topPipeImg, p.x, p.gapTop - PIPE_H, PIPE_W, PIPE_H, null);
            g2.drawImage(bottomPipeImg, p.x, p.gapTop + GAP, PIPE_W, PIPE_H, null);
        }

        // bird
        if (birdImg != null) {
            g2.drawImage(birdImg, bird.x, bird.y, bird.width, bird.height, null);
        } else {
            g2.setColor(Color.YELLOW); // fallback if image is missing
            g2.fillOval(bird.x, bird.y, bird.width, bird.height);
        }

        // score
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 36));
        drawOutlined(g2, String.valueOf(score), 15, 45);

        if (gameOver) {
            drawGameOver(g2);
        }
    }

    void drawGameOver(Graphics2D g2) {
        g2.setColor(new Color(0, 0, 0, 160));
        g2.fillRect(0, 0, BOARD_W, BOARD_H);

        g2.setColor(new Color(255, 80, 80));
        g2.setFont(new Font("Arial", Font.BOLD, 42));
        drawCentered(g2, "GAME OVER", 250);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 28));
        drawCentered(g2, "Score: " + score, 310);

        g2.setFont(new Font("Arial", Font.PLAIN, 16));
        drawCentered(g2, "R / SPACE : restart", 380);
        drawCentered(g2, "ESC : quit", 405);
    }

    // ---- small drawing helpers ----
    void drawCentered(Graphics2D g2, String text, int y) {
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(text, (BOARD_W - fm.stringWidth(text)) / 2, y);
    }

    void drawOutlined(Graphics2D g2, String text, int x, int y) {
        Color c = g2.getColor();
        g2.setColor(Color.BLACK);
        g2.drawString(text, x + 2, y + 2);
        g2.setColor(c);
        g2.drawString(text, x, y);
    }
}