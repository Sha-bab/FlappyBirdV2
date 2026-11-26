import javax.swing.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Face");
        FlappyBird game = new FlappyBird();

        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);  // centre on screen
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
