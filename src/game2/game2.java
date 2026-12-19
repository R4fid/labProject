package game2;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.HashSet;
import java.util.Set;
import javax.swing.*;

public class game2 {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {

        // Load track and car images
        final BufferedImage img = Assets.load("track.png");
        final BufferedImage carImg = Assets.load("car.png");

        if (img == null || carImg == null) {
            System.out.println("Images could not be loaded!");
            return;
        }

        gameLogic.initializeTrack(img, carImg);

        DrawObject[] gamebg = new DrawObject[2];
        JFrame[] frame = new JFrame[2];
        Set<String>[] pressedKeys = new HashSet[2];

        for (int i = 0; i < 2; i++) {
            pressedKeys[i] = new HashSet<>();

            gamebg[i] = new DrawObject(img, carImg, i);

            frame[i] = new JFrame("Player " + (i + 1));
            frame[i].setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame[i].setBounds(i * 400, 0, 400, 400);
            frame[i].add(gamebg[i]);
        }

        // Global key listener: works no matter which window has focus,
        // so both players can play on the same keyboard at the same time.
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(ev -> {
            boolean pressed = ev.getID() == KeyEvent.KEY_PRESSED;
            boolean released = ev.getID() == KeyEvent.KEY_RELEASED;
            if (!pressed && !released) {
                return false;
            }
            String key = KeyEvent.getKeyText(ev.getKeyCode()); // "W", "I", ...
            for (int p = 0; p < 2; p++) {
                for (String k : gameLogic.KEYS[p]) {
                    if (k.equals(key)) {
                        if (pressed) pressedKeys[p].add(key);
                        else pressedKeys[p].remove(key);
                    }
                }
            }
            return false;
        });

        int speed = 6;

        Timer gameLoop = new Timer(16, e -> {
            int[] viewW = new int[2];
            int[] viewH = new int[2];
            for (int i = 0; i < 2; i++) {
                viewW[i] = gamebg[i].getWidth();
                viewH[i] = gamebg[i].getHeight();
            }

            gameLogic.gameUpdate(pressedKeys, speed, viewW, viewH);

            for (int i = 0; i < 2; i++) {
                gamebg[i].repaint();
            }

            // Stop the timer when both players have finished
            if (gameLogic.gameOver[0] && gameLogic.gameOver[1]) {
                ((Timer) e.getSource()).stop();
            }
        });

        frame[0].setVisible(true);
        frame[1].setVisible(true);

        // Starting position (same start for both players)
        int startX = (int) (img.getWidth() * 0.315);
        int startY = (int) (img.getHeight() * 0.257);

        for (int i = 0; i < 2; i++) {
            variables.camX[i] = startX - gamebg[i].getWidth() / 2;
            variables.camY[i] = startY - gamebg[i].getHeight() / 2;
            variables.angle[i] = 0;
            gamebg[i].repaint();
        }

        // Start measuring race time, then start the game
        gameLogic.startRaceTimer();
        gameLoop.start();
    }
}
