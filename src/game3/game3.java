package game3;


import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.*;
import static javax.swing.WindowConstants.*;

public class game3 {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setSize(1000, 1000);

        JLabel game = new JLabel();
        game.setBounds(100, 100, 100, 100);
        game.setOpaque(true);
        game.setBackground(Color.red);
        game.setFocusable(true); // Needed so the JLabel can receive KeyListener events
        frame.add(game);

        final boolean[] keys = new boolean[4]; // 0=W, 1=A, 2=S, 3=D

        game.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                setKey(e.getKeyCode(), true);
            }

            @Override
            public void keyReleased(KeyEvent e) {
                setKey(e.getKeyCode(), false);
            }

            @Override
            public void keyTyped(KeyEvent e) {
                // Not needed for movement
            }

            private void setKey(int code, boolean pressed) {
                if (code == KeyEvent.VK_W) keys[0] = pressed;
                if (code == KeyEvent.VK_A) keys[1] = pressed;
                if (code == KeyEvent.VK_S) keys[2] = pressed;
                if (code == KeyEvent.VK_D) keys[3] = pressed;
            }
        });

        int speed = 6;
        Timer gameLoop = new Timer(16, e -> {
            int dx = 0;
            int dy = 0;

            if (keys[0]) dy -= speed; // W
            if (keys[2]) dy += speed; // S
            if (keys[1]) dx -= speed; // A
            if (keys[3]) dx += speed; // D

            if (dx != 0 || dy != 0) {
                game.setLocation(game.getX() + dx, game.getY() + dy);
            }
        });
        gameLoop.start();

        frame.setVisible(true);
        game.requestFocusInWindow(); // Ask for focus once the window is visible
    }
}