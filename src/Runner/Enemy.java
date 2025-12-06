package Runner;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Enemy extends Entity {

    private int hp;
    private final int maxHP;
    protected int x;
    protected int y;
    protected boolean moveLeft = true;
    protected boolean isAlive = true;
    protected int enemySpeed = 5;
    protected BufferedImage dragonSpriteSheet;
    protected Image dragonSprite;

    protected int [][] enemySpriteSheetCoords = {{36, 3, 164, 120}, {242, 30, 140, 120},
                                            {446, 30, 154, 120}, {652, 30, 156, 120},
            {36, 200, 164, 120}, {242, 200, 156, 120},
            {446, 200, 154, 120}, {652, 200, 156, 120},
             {242, 360, 140, 120},
            {446, 360, 154, 120}, {652, 360, 156, 120},
            {36, 520, 164, 120}, {242, 520, 140, 120},
            {446, 520, 154, 120}, {652, 520, 156, 120}};


    public Enemy(int hp) throws IOException {
        super(hp);
        this.maxHP = hp;
        x = 1200;
        y = 50;
        dragonSpriteSheet = ImageIO.read(new File("Kartinki/Dragon sprites.png"));



    }


    public void shoot(Projectile projectile) {
        if (isAlive) {
        projectile.x = getEntityBounds().x - 50;
        projectile.y = getEntityBounds().y - 50;
        projectile.state = true;
        }
    }

    public void makeDead() {
        isAlive = false;
        x = 1200;
    }
    public void makeAlive() {
        isAlive = true;
        hp = maxHP;
    }

    @Override
    public void changeHP(int i) {
        hp -= i;
    }

    @Override
    public void draw(Graphics g) {
        if (isAlive) {
            g.drawImage(dragonSprite, x, y, null);
        }
    }
@Override
    public int getHP() {
       return hp;
    }
    public void ismoveLeft() {
        if (x <= 30) {
            moveLeft = false;

        } else if(x >= 1050) {
            moveLeft = true;
        }
    }

    @Override
    public void move() {
        if (moveLeft && isAlive) {
            x -= enemySpeed;
        } else if (isAlive){
            x += enemySpeed;
        }
    }

    @Override
    public Rectangle getEntityBounds() {
        return new Rectangle(x, y, 160, 120);
    }

}
