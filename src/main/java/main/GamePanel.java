package main;

import entity.Player;

import javax.swing.*;
import java.awt.*;

/**
 * The main game panel that handles rendering.
 */
public class GamePanel extends JPanel implements Runnable {
    //SCREEN SETTINGS
    final int ORIGINAL_TILE_SIZE = 16; // 16 by 16 tiles for default size of entities
    final int SCALE = 3;

    public final int TILE_SIZE = ORIGINAL_TILE_SIZE*SCALE; //48 by 48
    final int MAX_SCREEN_COL = 16;
    final int MAX_SCREEN_ROW = 12;

    final int SCREEN_WIDTH = TILE_SIZE*MAX_SCREEN_COL; //768 pixels
    final int SCREEN_HEIGHT = TILE_SIZE*MAX_SCREEN_ROW; //576 pixels

    //FPS
    int FPS = 60;

    Thread gameThread; //for game clock
    KeyHandler keyH = new KeyHandler();
    Player player = new Player(this, keyH);

    //Set Player's default positions
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 4;

    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = (double) 1000000000 /FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;

        while(gameThread != null) {
            update();
            repaint();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime /= 1000000; // ns to ms

                if (remainingTime < 0) {
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime += drawInterval;

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void update() {
        player.update();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;
        player.draw(g2);
        g2.dispose();
    }
}
