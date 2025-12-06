package Runner;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;


public class Player extends Entity {

    private final int coordX;
    private int coordY;
    private int ySpeed;
    private int ground = 400;
    protected BufferedImage playerSpriteSheet;
    protected Image playerSprite;

    private int gravity = 1;
    protected boolean isInAir = false;
    protected boolean isCrouching = false;
    private int hp;
    private final int maxHP;

    private int jumpCharges = 2;

    protected int[][]  spriteSheetCoords =

            {{361, 117, 45 ,40},
            {17, 170, 30, 38}, {64, 170, 26, 38},
            {106, 169, 26, 38}, {148, 168, 26, 38}, {191, 168, 38, 38},
            {245, 170, 38, 38}, {308, 172, 26, 38}, {351, 171, 31, 38},
            {398, 170, 41, 38}, {456, 170, 35, 38}, {508, 170, 26, 38},
            {551, 170, 33, 38}, {599, 170, 41, 38}, {657, 170, 35, 38},
            {15, 236, 35,37}, {64, 236, 35, 37}, {112, 236, 35, 37},
            {160, 236, 30, 37}, {205, 236, 35, 37}, {252, 236, 35, 37},
            {300, 236, 33, 37}, {348, 236, 30, 37}, {402, 236, 35, 37},
            {450, 236, 35, 37}, {500, 236, 35, 37}, {549, 236, 35, 37},
            {599, 236, 35, 37}, {649, 236, 35, 37},
            {15, 549, 20, 47}, {52, 549, 20, 47}, {88, 549, 25, 47},
            {129, 549, 28, 47}, {174, 549, 25, 47}, {215, 549, 20, 47},
            {252, 549, 20, 47}, {288, 549,25,47}, {328, 549, 30, 47},
            {373, 549, 25, 47}, {421, 550, 37, 40}, {475, 550, 37, 40},
            {528, 549, 36, 47}
    };









    public Player(int hp) throws IOException {
        super(hp);
        coordX = 100;
        coordY = ground;
        ySpeed = 0;
        this.maxHP = hp;

        try {
            playerSpriteSheet = ImageIO.read(new File("Kartinki/sonic.png"));
        } catch (IOException e) {
            throw new IOException(e);
        }

    }
    public void crouch() {
        isCrouching = true;
        ground = 410;

    }
    public void unCrouch(){
        isCrouching = false;
        ground = 400;
    }
    public void jump() {
        gravity = 1;
        if (coordY == ground || jumpCharges !=0) {
            int jumpSpeed = -20;
            ySpeed = jumpSpeed;
            coordY += jumpSpeed;
            jumpCharges -= 1;
        }
        isInAir = true;
    }
    public void setToTheGround() {
        gravity = 20;
    }

    public void shoot(Projectile projectile) {
        projectile.x = getEntityBounds().x + 50;
        projectile.y = getEntityBounds().y + 15;
        projectile.state = true;
    }

    public void move() {

            if (coordY < ground) {
                ySpeed +=  gravity;
            } else {
               ySpeed = 0;
                coordY = ground;
                isInAir = false;
                jumpCharges = 2;
            }
            coordY += ySpeed;


    }



    public void draw(Graphics g) {
       g.drawImage(playerSprite, 100,  coordY, null);
    }

    @Override
    public int getWidth() {
        return super.getWidth();
    }

    @Override
    public int getHeight() {
        return super.getHeight();
    }

    @Override
    public int getHP() {
        return hp;
    }

    @Override
    public void changeHP(int i) {
        hp -= i;
    }
    public void refillHP() {
        hp = maxHP;
    }

    @Override
    public Rectangle getEntityBounds() {
        if(isCrouching) {
            return new Rectangle(coordX,  coordY,30, 15 );
        } else {
        return new Rectangle(coordX,  coordY,30, 50 );
    }
    }


}
