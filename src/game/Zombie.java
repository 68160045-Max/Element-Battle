package game;

import java.awt.*;

public class Zombie {

    int x;
    int y = 300;

    int width = 40;
    int height = 40;

    int speed;

    int health;
    int maxHealth;

    String type;

    // 🔥 ใช้ค่าคงที่ กันพิมพ์ผิด
    public static final String SMALL = "SMALL";
    public static final String NORMAL = "NORMAL";
    public static final String BIG = "BIG";

    public Zombie(int x){

        this.x = x;

        double rand = Math.random();

        if(rand < 0.33){
            type = SMALL;
            speed = 5;
            maxHealth = 1;
            width = 25;
            height = 25;
        }
        else if(rand < 0.66){
            type = NORMAL;
            speed = 2;
            maxHealth = 3;
        }
        else{
            type = BIG;
            speed = 1;
            maxHealth = 10;
            width = 60;
            height = 60;
            y = 280;
        }

        health = maxHealth;
    }

    public void move(int playerX){
        if(x < playerX){
            x += speed;
        }else{
            x -= speed;
        }
    }

    public void takeDamage(int dmg){
        health -= dmg;
        if(health < 0){
            health = 0;
        }
    }

    public boolean isDead(){
        return health <= 0;
    }

    // 🔥 เพิ่ม: คะแนนตามประเภท
    public int getScore(){
        if(type.equals(SMALL)) return 1;
        if(type.equals(NORMAL)) return 3;
        return 5; // BIG
    }

    public void draw(Graphics g){

        // สี
        if(type.equals(SMALL)){
            g.setColor(Color.PINK);
        }
        else if(type.equals(NORMAL)){
            g.setColor(Color.RED);
        }
        else{
            g.setColor(Color.DARK_GRAY);
        }

        g.fillRect(x, y, width, height);

        // ===== ชื่อ =====
        g.setColor(Color.BLACK);
        g.drawString(type, x, y - 25);

        drawHealthBar(g);
    }

    public void drawHealthBar(Graphics g){

        int barWidth = width;
        int barHeight = 5;

        int hpWidth = (int)((double)health / maxHealth * barWidth);

        int barX = x;
        int barY = y - 15;

        // พื้นหลัง
        g.setColor(Color.GRAY);
        g.fillRect(barX, barY, barWidth, barHeight);

        // เลือด
        g.setColor(Color.RED);
        g.fillRect(barX, barY, hpWidth, barHeight);
    }
}