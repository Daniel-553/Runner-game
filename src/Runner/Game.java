package Runner;


import java.io.IOException;

public class Game implements Runnable {


    GamePanel gamePanel;
    GameWindow gameWindow;
    public Game() throws IOException{
        gamePanel = new GamePanel();
        gameWindow = new GameWindow(gamePanel);
        gamePanel.requestFocus();



    }


    public void run() {
        int fps_set = 120;
        long timeForFrame = 1000000000 / fps_set;
        long lastFrame = System.nanoTime();
        long now;

        while (true) {
            now = System.nanoTime();
            if (now - lastFrame >= timeForFrame) {
                gamePanel.repaint();
                lastFrame = now;
            } else {
                try {
                    long sleepTime = (timeForFrame - (now - lastFrame)) / 1000000;
                    if (sleepTime > 0) {
                        Thread.sleep(sleepTime);
                    } else {

                        Thread.yield();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
}
