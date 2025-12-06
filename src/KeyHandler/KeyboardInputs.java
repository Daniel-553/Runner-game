package KeyHandler;

import Runner.GamePanel;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyboardInputs implements KeyListener {

    private final GamePanel panel;
public KeyboardInputs(GamePanel gamePanel) {

    this.panel = gamePanel;
}
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_SPACE -> {
                panel.getPlayer().jump();
                System.out.println("lllll");
            }
            case KeyEvent.VK_S -> {
                panel.getPlayer().setToTheGround();
                panel.getPlayer().crouch();}
            case KeyEvent.VK_V -> panel.getPlayer().shoot(panel.getBullet());
            default -> System.out.println("nothing");
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_SPACE -> System.out.println(" ");

            case KeyEvent.VK_S -> panel.getPlayer().unCrouch();
            default -> System.out.println("nothing");
        }

}
}
