package Runner;

import javax.swing.*;
import java.awt.*;

public class Obstacle extends JLabel {

 protected int y = 380;
protected int x;
protected int speed = 5;
    Image image;
    public Obstacle(Image image)  {
        this.x = 1200;
        this.image = image;


    }

    public int getX() {
        return x;
    }



    public void move() {
            x -= speed;
    }


    public Image getImage() {
        return image;
    }


    public void draw(Graphics g) {
        if (x > -150) {
            g.drawImage(image, x , y , null);
        }
    }




    @Override
    public int getHeight() {
        return super.getHeight();
    }

    @Override
    public int getWidth() {
        return super.getWidth();
    }

    @Override
    public int getY() {
        return y;
    }



    public Rectangle getObstacleBounds() {
        return new Rectangle(x, y, image.getWidth(null), image.getHeight(null));

    }




    }




