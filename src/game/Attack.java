package game;

import java.awt.*;

public class Attack {

    int x;
    int y;

    int speed = 8;

    String element;

    // ทิศทางพลัง
    boolean directionRight;

    public Attack(int x, int y, String element, boolean directionRight){
        this.x = x;
        this.y = y;
        this.element = element;
        this.directionRight = directionRight;
    }

    public void move(){

        if(directionRight){
            x += speed;
        }else{
            x -= speed;
        }
    }

    // 🔥 เพิ่ม: ดาเมจตามธาตุ
    public int getDamage(){

        if(element.equals("Fire")){
            return 2;
        }
        else if(element.equals("Water")){
            return 1;
        }
        else if(element.equals("Earth")){
            return 3;
        }
        else if(element.equals("Air")){
            return 1;
        }

        return 1;
    }

    public void draw(Graphics g){

        // FIRE
        if(element.equals("Fire")){
            g.setColor(Color.RED);
            g.fillOval(x, y, 20, 20);

            g.setColor(Color.ORANGE);
            g.fillOval(x+5, y+5, 10, 10);
        }

        // WATER
        else if(element.equals("Water")){
            g.setColor(Color.CYAN);
            g.fillRect(x, y, 30, 10);
        }

        // AIR
        else if(element.equals("Air")){
            g.setColor(Color.WHITE);
            g.drawOval(x, y, 25, 25);
        }

        // EARTH
        else if(element.equals("Earth")){
            g.setColor(new Color(139,69,19));
            g.fillRect(x, y, 20, 20);
        }
    }
}