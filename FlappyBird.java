import java.awt.*;
import javax.swing.*;

public class FlappyBird extends JPanel {

    static final int BOARD_W = 360;
    static final int BOARD_H = 640;

    FlappyBird() {
        setPreferredSize(new Dimension(BOARD_W, BOARD_H));
        setFocusable(true);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(112, 197, 206));   // sky blue placeholder
        g.fillRect(0, 0, BOARD_W, BOARD_H);
    }
}
