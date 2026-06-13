package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.security.Key;

public class KeyHandler implements KeyListener {
    public boolean isPressUp, isPressDown, isPressLeft, isPressRight;

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_W) {
            isPressUp = true;
        }
        if (code == KeyEvent.VK_S) {
            isPressDown = true;
        }
        if (code == KeyEvent.VK_A) {
            isPressLeft = true;
        }
        if (code == KeyEvent.VK_D) {
            isPressRight = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_W) {
            isPressUp = false;
        }
        if (code == KeyEvent.VK_S) {
            isPressDown = false;
        }
        if (code == KeyEvent.VK_A) {
            isPressLeft = false;
        }
        if (code == KeyEvent.VK_D) {
            isPressRight = false;
        }
    }
}
