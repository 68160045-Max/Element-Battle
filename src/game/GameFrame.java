package game;

import javax.swing.JFrame;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameFrame extends JFrame {

    GamePanel panel;

    boolean isFullScreen = false;
    GraphicsDevice device;

    public GameFrame(){

        panel = new GamePanel();

        this.add(panel);
        this.setTitle("Element Battle");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 400);
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        // 🔥 เอาไว้ใช้ fullscreen
        device = GraphicsEnvironment
                .getLocalGraphicsEnvironment()
                .getDefaultScreenDevice();

        // 🔥 key ควบคุมหน้าจอ
        this.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e){

                // F11 = toggle fullscreen
                if(e.getKeyCode() == KeyEvent.VK_F11){
                    toggleFullScreen();
                }

                // ESC = ออกจาก fullscreen
                if(e.getKeyCode() == KeyEvent.VK_ESCAPE && isFullScreen){
                    exitFullScreen();
                }
            }
        });
    }

    // 🔥 เปิด/ปิด fullscreen
    public void toggleFullScreen(){

        if(!isFullScreen){
            enterFullScreen();
        }else{
            exitFullScreen();
        }
    }

    // 🔥 เข้า fullscreen
    public void enterFullScreen(){

        dispose(); // รีเซ็ตหน้าต่าง
        setUndecorated(true); // เอาขอบออก
        setResizable(false);

        device.setFullScreenWindow(this);

        isFullScreen = true;
    }

    // 🔥 ออกจาก fullscreen
    public void exitFullScreen(){

        dispose();
        setUndecorated(false);
        setResizable(false);

        device.setFullScreenWindow(null);

        setSize(800, 400);
        setLocationRelativeTo(null);
        setVisible(true);

        isFullScreen = false;
    }
}