package Runner;

import javax.swing.*;

public class GameWindow extends JFrame {


    public GameWindow(GamePanel panel) {
        JFrame window = new JFrame();
        window.setSize(1000, 500);
        window.setDefaultCloseOperation(EXIT_ON_CLOSE);
        window.add(panel);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
}
