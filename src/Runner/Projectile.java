package Runner;

import java.awt.*;

public class Projectile {
    private int speed;
    protected int x;
    protected boolean state = false;
    protected boolean canBreakObstacle = true;
    protected int y;
    Image image;

    public Projectile(Image image) {
        this.image = image;
        speed = 10;
    }
    public int getX() {
        return x;
    }
    public boolean isBulletThere() {
        return state;
    }
    public void move() {
        if(isBulletThere()) {
        x += speed;
     } else {
            x = -200;
        }
    }
    public void mov1e() {
        if(isBulletThere()) {
            x -= speed;
        } else {
            x = -200;
        }
    }

 public void projectilesdistance() {
        if (!state) {
            x = -2000;
            y = 0;
        }
 }
    public Rectangle getProjectileBounds() {
        return new Rectangle(x, y, image.getWidth(null), image.getHeight(null));
    }
    public  void draw(Graphics g) {
        if (isBulletThere()) {
        g.drawImage(image, x, y, null);
    }
    }
}
