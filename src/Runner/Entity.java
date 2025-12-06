package Runner;

import javax.swing.*;
import java.awt.*;

public class Entity extends JLabel {

    private int hp;
    private final int x;
    private final int y;

    public Entity(int hp) {
        this.hp = hp;
        x = 0;
        y = 0;

    }

    public void move() {

    }

    public void shoot(Projectile projectile) {

    }
    public void draw(Graphics g) {

    }
    public void changeHP(int i) {
        hp -= i;
    }
    public Rectangle getEntityBounds() {
        return new Rectangle(x, y, 30 ,52);
    }

    public int getHP() {
        return hp;
    }

}
