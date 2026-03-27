package game;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GamePanel extends JPanel {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 400;

    Player player = new Player();

    ArrayList<Zombie> zombies = new ArrayList<>();
    ArrayList<Attack> attacks = new ArrayList<>();

    int score = 0;

    Timer timer;

    boolean leftPressed = false;
    boolean rightPressed = false;

    boolean isGameOver = false;
    boolean isGameStarted = false;

    // 🔥 ปุ่มทั้งหมด
    Rectangle startBtn = new Rectangle(300, 200, 200, 40);
    Rectangle startExitBtn = new Rectangle(300, 260, 200, 40);

    Rectangle restartBtn = new Rectangle(300, 230, 200, 40);
    Rectangle exitBtn = new Rectangle(300, 280, 200, 40);

    double scaleX;
    double scaleY;

    public GamePanel(){

        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.GREEN);
        this.setFocusable(true);
        this.requestFocusInWindow();

        zombies.add(new Zombie(0));
        zombies.add(new Zombie(760));

        // 🎮 Keyboard
        this.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e){

                if(!isGameStarted) return;

                if(e.getKeyCode() == KeyEvent.VK_A) leftPressed = true;
                if(e.getKeyCode() == KeyEvent.VK_D) rightPressed = true;

                if(e.getKeyCode() == KeyEvent.VK_SPACE) player.jump();

                if(e.getKeyCode() == KeyEvent.VK_1) player.setElement("Fire");
                if(e.getKeyCode() == KeyEvent.VK_2) player.setElement("Water");
                if(e.getKeyCode() == KeyEvent.VK_3) player.setElement("Earth");
                if(e.getKeyCode() == KeyEvent.VK_4) player.setElement("Air");
            }

            @Override
            public void keyReleased(KeyEvent e){

                if(e.getKeyCode() == KeyEvent.VK_A) leftPressed = false;
                if(e.getKeyCode() == KeyEvent.VK_D) rightPressed = false;
            }
        });

        // 🖱 Mouse
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e){

                Point p = e.getPoint();

                int mx = (int)(p.x / scaleX);
                int my = (int)(p.y / scaleY);

                // 🔥 หน้า Start
                if(!isGameStarted){

                    if(startBtn.contains(mx, my)){
                        isGameStarted = true;
                        timer.start();
                    }

                    if(startExitBtn.contains(mx, my)){
                        System.exit(0);
                    }
                }

                // 🔥 ตอนเล่น
                else if(!isGameOver){
                    attack();
                }

                // 🔥 Game Over
                else{
                    if(restartBtn.contains(mx, my)) restartGame();
                    if(exitBtn.contains(mx, my)) System.exit(0);
                }
            }
        });

        timer = new Timer(16, e -> updateGame());
    }

    public void updateGame(){

        if(!isGameStarted || isGameOver){
            repaint();
            return;
        }

        if(leftPressed) player.moveLeft();
        if(rightPressed) player.moveRight();

        player.update();

        for(Zombie z : zombies){
            z.move(player.x);

            if(Math.abs(z.x - player.x) < 35){
                player.takeDamage(1);
            }
        }

        for(int i = attacks.size()-1; i >= 0; i--){
            Attack a = attacks.get(i);
            a.move();

            if(a.x < 0 || a.x > WIDTH){
                attacks.remove(i);
            }
        }

        for(int i = attacks.size()-1; i >= 0; i--){

            Attack a = attacks.get(i);

            for(int j = zombies.size()-1; j >= 0; j--){

                Zombie z = zombies.get(j);

                if(Math.abs(a.x - z.x) < 30){

                    z.takeDamage(a.getDamage());
                    attacks.remove(i);

                    if(z.isDead()){
                        score += z.getScore();
                        zombies.remove(j);
                        spawnZombie();
                    }

                    break;
                }
            }
        }

        if(player.isDead()) gameOver();

        repaint();
    }

    public void spawnZombie(){
        if(Math.random() < 0.5) zombies.add(new Zombie(0));
        else zombies.add(new Zombie(760));
    }

    public void attack(){

        int attackX = player.facingRight
                ? player.x + player.width
                : player.x - 20;

        attacks.add(new Attack(
                attackX,
                player.y + 10,
                player.element,
                player.facingRight
        ));
    }

    public void gameOver(){
        isGameOver = true;
    }

    public void restartGame(){

        player = new Player();

        zombies.clear();
        zombies.add(new Zombie(0));
        zombies.add(new Zombie(760));

        attacks.clear();
        score = 0;
        isGameOver = false;

        timer.start();
    }

    @Override
    public void paintComponent(Graphics g){

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        scaleX = getWidth() / (double) WIDTH;
        scaleY = getHeight() / (double) HEIGHT;

        g2.scale(scaleX, scaleY);

        // 🔥 ===== START MENU =====
        if(!isGameStarted){

            g2.setFont(new Font("Arial", Font.BOLD, 40));
            g2.setColor(Color.BLACK);
            g2.drawString("ELEMENT BATTLE", 200, 150);

            // START
            g2.setColor(Color.WHITE);
            g2.fillRect(startBtn.x, startBtn.y, startBtn.width, startBtn.height);
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 20));
            g2.drawString("START", startBtn.x + 65, startBtn.y + 25);

            // EXIT 🔥
            g2.setColor(Color.WHITE);
            g2.fillRect(startExitBtn.x, startExitBtn.y, startExitBtn.width, startExitBtn.height);
            g2.setColor(Color.BLACK);
            g2.drawString("EXIT", startExitBtn.x + 75, startExitBtn.y + 25);

            return;
        }

        // 🔥 ===== GAME =====
        g2.setColor(Color.GRAY);
        g2.fillRect(0, 340, 800, 60);

        player.draw(g2);

        for(Zombie z : zombies) z.draw(g2);
        for(Attack a : attacks) a.draw(g2);

        g2.setColor(Color.BLACK);
        g2.drawString("Score: " + score, 20, 20);
        g2.drawString("Element: " + player.element, 20, 60);

        drawHearts(g2);

        // 🔥 ===== GAME OVER =====
        if(isGameOver){

            g2.setFont(new Font("Arial", Font.BOLD, 40));
            g2.setColor(Color.RED);
            g2.drawString("GAME OVER", 260, 180);

            g2.setFont(new Font("Arial", Font.BOLD, 20));
            g2.setColor(Color.BLACK);
            g2.drawString("Final Score: " + score, 310, 220);

            // Restart
            g2.setColor(Color.WHITE);
            g2.fillRect(restartBtn.x, restartBtn.y, restartBtn.width, restartBtn.height);
            g2.setColor(Color.BLACK);
            g2.drawString("Restart", restartBtn.x + 60, restartBtn.y + 25);

            // Exit
            g2.setColor(Color.WHITE);
            g2.fillRect(exitBtn.x, exitBtn.y, exitBtn.width, exitBtn.height);
            g2.setColor(Color.BLACK);
            g2.drawString("Exit", exitBtn.x + 75, exitBtn.y + 25);
        }
    }

    public void drawHearts(Graphics2D g2){

        int hearts = player.health / 10;
        g2.setColor(Color.RED);

        for(int i = 0; i < hearts; i++){

            int x = 20 + (i * 25);
            int y = 24;

            g2.fillOval(x, y, 12, 12);
            g2.fillOval(x + 10, y, 12, 12);

            int[] xs = {x, x + 22, x + 11};
            int[] ys = {y + 10, y + 10, y + 24};

            g2.fillPolygon(xs, ys, 3);
        }
    }
}