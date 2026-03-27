package game;

import java.awt.*;

public class Player {

    int x = 380;
    int y = 300;

    int width = 40;
    int height = 40;

    int speed = 4;

    // ระบบเลือด
    int health = 100;

    // ธาตุของผู้เล่น
    String element = "Fire";

    // ทิศทางตัวละคร
    boolean facingRight = true;

    int yVelocity = 0;
    int gravity = 1;

    boolean isJumping = false;

    public void moveLeft(){
        x -= speed;
        facingRight = false;
    }

    public void moveRight(){
        x += speed;
        facingRight = true;
    }

    public void jump(){
        if(!isJumping){
            yVelocity = -12;
            isJumping = true;
        }
    }

    public void update(){

        // gravity
        yVelocity += gravity;
        y += yVelocity;

        // ground check
        if(y >= 300){
            y = 300;
            yVelocity = 0;
            isJumping = false;
        }

    }

    // เปลี่ยนธาตุ
    public void setElement(String element){
        this.element = element;
    }

    // ลดเลือด
    public void takeDamage(int dmg){
        health -= dmg;

        if(health < 0){
            health = 0;
        }
    }

    // เช็คว่าตายหรือยัง
    public boolean isDead(){
        return health <= 0;
    }

    public void draw(Graphics g){

        // เปลี่ยนสีตามธาตุ
        if(element.equals("Fire")){
            g.setColor(Color.RED);
        }
        else if(element.equals("Water")){
            g.setColor(Color.CYAN);
        }
        else if(element.equals("Earth")){
            g.setColor(new Color(139,69,19));
        }
        else if(element.equals("Air")){
            g.setColor(Color.WHITE);
        }
        else{
            g.setColor(Color.BLUE);
        }

        // ตัวละคร
        g.fillRect(x, y, width, height);

        // ตา (บอกทิศ)
        g.setColor(Color.BLACK);

        if(facingRight){
            g.fillOval(x + 25, y + 10, 6, 6);
        }else{
            g.fillOval(x + 8, y + 10, 6, 6);
        }

        // ชื่อ player
        g.drawString("Player - " + element, x - 5, y - 5);

    }

}