package Runner;


import KeyHandler.KeyboardInputs;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.File;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

public class GamePanel extends JPanel {

    public int[] randomIntegers =
            IntStream
                    .generate( ( ) -> ThreadLocalRandom.current().nextInt( 0 , 5 ))
                    .limit( 3000)
                    .toArray();

    JButton restart;
    private final Image back;
    private final Image lostBack;
    private final Player player;
    private final Enemy dragon;
   private final Image coneImage;
    private final Image cactucImage;
    private final Image boxesImage;
    private final Image bombImage;
    private final Image wallImage;
    private final Obstacle[] obstacles;
    public boolean running = true;
    private int score = 0;
    private int time = 0;
    private String scoreSctring;
    private String timeString;
    private int i = 1, j = 29, k = 0, d = 0;

    Projectile bullet;
    Projectile fireballz;





    public GamePanel() throws IOException {
        player = new Player(2);
        restart = new JButton();
        dragon = new Enemy(2);

        addKeyListener(new KeyboardInputs(this));


        Timer timer3 = getTimer3();
        timer3.start();
        Timer timer5 = getTimer2();
        timer5.start();


        coneImage = loadScaledImage("Kartinki/cone.jpeg", 50, 62);
        cactucImage = loadScaledImage("Kartinki/goodCactus.png", 50, 62);
        boxesImage = loadScaledImage("Kartinki/boxes.png", 50, 62);
        bombImage = loadScaledImage("Kartinki/bomb.png", 50, 62);
        wallImage = loadScaledImage("Kartinki/wall.png", 150, 410);
        Image bulletI = loadScaledImage("Kartinki/projectilez.png", 30, 20);
        Image fireball = loadScaledImage("Kartinki/fireball.png", 100, 100);


        bullet = new Projectile(bulletI);
        fireballz = new Projectile(fireball);

        obstacles = new Obstacle[7];
        for (int i = 0; i < obstacles.length; i++) {
            obstacles[i] = createRandomObstacle();
            obstacles[i].x += i * 400;
        }

        BufferedImage background = ImageIO.read(new File("Kartinki/background.jpg"));
        BufferedImage lostBackground = ImageIO.read(new File("Kartinki/sadPepe.jpeg"));
            back = background.getScaledInstance(2000, 500, Image.SCALE_DEFAULT);
            lostBack = lostBackground.getScaledInstance(1000, 500, Image.SCALE_DEFAULT);
        Timer timer4 = new Timer(16, this::actionPerformed);
        timer4.start();
    }


    public void obstacleCollision(Obstacle obst1, Obstacle[] obsts) {
        for (Obstacle obst2 : obsts) {
            if (!obst1.getObstacleBounds().equals(obst2.getObstacleBounds())) {
                if (obst1.getObstacleBounds().intersects(obst2.getObstacleBounds()))
//                        || obst1.getObstacleBounds().x <= obst2.getObstacleBounds().x + 5
//                        || obst1.getObstacleBounds().x <= obst2.getObstacleBounds().x - 5 )
                {
                    obst2.x = 1000 + new Random().nextInt(2800);
                }
                } else if (obst1.getImage().toString().equals(wallImage.toString()) && !obst2.getImage().toString().equals(wallImage.toString())) {
                    if (obst1.getObstacleBounds().x + obst1.getWidth()  <= obst2.getObstacleBounds().x
                           && obst1.getObstacleBounds().x - obst1.getWidth()   >= obst2.getObstacleBounds().x) {
                       obst2.x = 2000 + new Random().nextInt(2800);
                   } else if (obst1.getObstacleBounds().x + obst1.getWidth()  >= obst2.getObstacleBounds().x
                            && obst1.getObstacleBounds().x - obst1.getWidth()   <= obst2.getObstacleBounds().x) {
                        obst2.x = 2000 + new Random().nextInt(2800);
                    }
                }
               }
            }


    private Image loadScaledImage(String path, int width, int height) throws IOException {
        BufferedImage image = ImageIO.read(new File(path));
        return image.getScaledInstance(width, height, Image.SCALE_DEFAULT);
    }

    private Obstacle createRandomObstacle() {
        Obstacle obst;
        Image[] images = {coneImage, cactucImage, boxesImage, bombImage, wallImage};
        int randomIndex = new Random().nextInt(3000);
        obst = new Obstacle(images[randomIntegers[randomIndex]]);
        if (obst.getImage().toString().equals(wallImage.toString())) {
            obst.y = 0;
        }
        return obst;
    }


    private Timer getTimer3() {
        ActionListener actionListener = e -> {
            i++;
            if (i == 29) {
                i = 1;
            }
            revalidate();
            repaint();
        };
        ActionListener actionListener1 = e -> {
            k++;
            if (k == 1) {
                k = 0;
            }
            revalidate();
            repaint();
        };
        Timer timer2 = getTimer(actionListener);
        timer2.start();
        Timer timer3 = new Timer(16, actionListener1);
        timer3.setInitialDelay(0);
        return timer3;
    }

    private Timer getTimer(ActionListener actionListener) {
        ActionListener actionListener2 = e -> {
            j++;
            if (j == player.spriteSheetCoords.length - 3) {
                j = 29;
                j++;
            }
            if (!player.isInAir) {
                j = 29;
            }
            revalidate();
            repaint();
        };
        Timer timer = new Timer(16, actionListener);
        timer.setInitialDelay(0);
        timer.start();
        Timer timer2 = new Timer(16, actionListener2);
        timer2.setInitialDelay(0);
        return timer2;
    }

    private Timer getTimer2() {
        ActionListener actionListener3 = e -> {
            d++;
            if (d == dragon.enemySpriteSheetCoords.length) {
                d = 0;
            }
            revalidate();
            repaint();
        };
        Timer timer = new Timer(60, actionListener3);
        timer.setInitialDelay(0);
        return timer;
    }

    private void remove(Obstacle[] obstacles) {
        for (Obstacle obst : obstacles) {
            obst.x = -170;
        }
    }

    private void timings() {
        if (time % 600 == 0 && !dragon.isAlive) {
            dragon.makeAlive();

        }
        if ( time % 600 == 0) {
            for (Obstacle obs : obstacles) {
                bullet.canBreakObstacle = true;
                if (obs.speed <10) {
                    obs.speed += 1;
                }
            }
        }
        if (time % 900 == 0) {
            dragon.shoot(fireballz);

        }

    }




    private void actionPerformed(ActionEvent e) {
        if (running) {
            timings();
            score++;
            time++;


            scoreSctring = String.valueOf(score);
            timeString = String.valueOf(time/60);
            player.move();
            dragon.ismoveLeft();
            dragon.move();
            bullet.move();
            fireballz.mov1e();
            bullet.projectilesdistance();

            for (Obstacle obstacle : obstacles) {
                obstacle.move();
                obstacleCollision(obstacle, obstacles);
                if (player.getEntityBounds().intersects(obstacle.getObstacleBounds())) {
                   if(player.getHP() > 0) {
                       obstacle.x = 1000 + new Random().nextInt(2800);
                        player.changeHP(1);
                   } else {
                       running = false;
                   }
                }
                if (obstacle.x < -150) {
                    obstacle.x = 1000 + new Random().nextInt(2800);
                }

                if(bullet.getProjectileBounds().intersects(obstacle.getObstacleBounds())) {
                    if (bullet.canBreakObstacle) {
                        bullet.state = false;
                        obstacle.x = 1000 + new Random().nextInt(2800);
                        bullet.canBreakObstacle = false;
                    } else {
                        bullet.state = false;
                    }
                }

            }


            if (player.getEntityBounds().intersects(dragon.getEntityBounds())) {
                dragon.makeDead();
                running = false;

            }
            if(player.getEntityBounds().intersects(fireballz.getProjectileBounds())) {
                running = false;
            }
            if (dragon.getEntityBounds().intersects(bullet.getProjectileBounds())) {
                bullet.state = false;
                if (dragon.getHP() > 0) {
                    dragon.changeHP(2);
                } else {
                    dragon.makeDead();

                }

            }


        } else {
           remove(obstacles);
           dragon.makeDead();
           bullet.state = false;
           fireballz.state = false;

        }
        revalidate();
        repaint();
    }


    public void getSprites() {
        if (!player.isInAir && !player.isCrouching) {
            player.playerSprite = player.playerSpriteSheet.getSubimage(player.spriteSheetCoords[i][0], player.spriteSheetCoords[i][1],
                    player.spriteSheetCoords[i][2], player.spriteSheetCoords[i][3]);
        } else if (player.isInAir) {
            player.playerSprite = player.playerSpriteSheet.getSubimage(player.spriteSheetCoords[j][0], player.spriteSheetCoords[j][1],
                    player.spriteSheetCoords[j][2], player.spriteSheetCoords[j][3]);
        } else {
            player.playerSprite = player.playerSpriteSheet.getSubimage(player.spriteSheetCoords[k][0], player.spriteSheetCoords[k][1],
                    player.spriteSheetCoords[k][2], player.spriteSheetCoords[k][3]);

        }
        dragon.dragonSprite = dragon.dragonSpriteSheet.getSubimage(dragon.enemySpriteSheetCoords[d][0],dragon.enemySpriteSheetCoords[d][1],
                dragon.enemySpriteSheetCoords[d][2],dragon.enemySpriteSheetCoords[d][3]);

    }


    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (running) {
            g.drawImage(back, 0, 0, null);
            getSprites();
            for (Obstacle obstacle : obstacles) {
                obstacle.draw(g);

            }
            player.draw(g);
            fireballz.draw(g);
            dragon.draw(g);
            bullet.draw(g);
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Score: " + scoreSctring, 50, 50);
            g.drawString("Time: " + timeString, 50, 100);
            if (bullet.canBreakObstacle) {
                g.drawString("Powerful bullet is ready", 50, 150);
            }

        } else {

            gameOver(g);
            this.setLayout(null);
            restart.setBounds(400, 300, 200, 100);
            restart.setVisible(false);
            restart.setText("Restart");
            this.add(restart);
            restart.setVisible(true);
            if(restart.getModel().isPressed()) {
                running = true;
                restart.setVisible(false);
                player.refillHP();
                score = 0;
                time = 0;
                for (Obstacle ob : obstacles) {
                    ob.speed = 5;
                }
                dragon.makeAlive();
                bullet.canBreakObstacle = true;
            }

        }
    }

    private void gameOver(Graphics g) {

        g.drawImage(lostBack, 0, 0, null);
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", 350, 100);
        g.setFont(new Font("Arial", Font.BOLD, 30));

        g.drawString("Your score: " + scoreSctring, 360, 180);
        g.drawString("Time survived: " + timeString, 360, 230);
    }

    public Player getPlayer() {
        return player;
    }
    public Projectile getBullet() { return bullet; }
}
