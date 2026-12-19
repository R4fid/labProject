
package game2;

import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import javax.swing.*;

public class game2 {

    public static void main(String[] args) throws IOException {

        // Load track and car images
        final BufferedImage img = Assets.load("track.png");
        final BufferedImage carImg = Assets.load("car.png");

        if (img == null || carImg == null) {
            System.out.println("Images could not be loaded!");
            return;
        }

        // Initialize collision detection
        gameLogic.initializeTrack(img, carImg);

        // Create game panel
        DrawObject gamebg = new DrawObject(img, carImg);

        JFrame frame = new JFrame("Racing Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.add(gamebg);

        // Store currently pressed keys
        Set<String> pressedKeys = new HashSet<>();

        JComponent root = frame.getRootPane();

        InputMap im = root.getInputMap(
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        ActionMap am = root.getActionMap();

        // WASD controls
        String[] keys = {"W", "A", "S", "D"};

        for (String key : keys) {

            String pressName = "press_" + key;
            String releaseName = "release_" + key;

            im.put(
                    KeyStroke.getKeyStroke("pressed " + key),
                    pressName
            );

            im.put(
                    KeyStroke.getKeyStroke("released " + key),
                    releaseName
            );

            am.put(pressName, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    pressedKeys.add(key);
                }
            });

            am.put(releaseName, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    pressedKeys.remove(key);
                }
            });
        }

        // Car speed
        int speed = 6;

        // Game loop
        Timer gameLoop = new Timer(16, e -> {

            gameLogic.gameUpdate(
                    pressedKeys,
                    speed,
                    gamebg.getWidth(),
                    gamebg.getHeight()
            );

            gamebg.repaint();

            // Stop the timer when the finish line is reached
            if (gameLogic.gameOver) {
                ((Timer) e.getSource()).stop();
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Get actual panel dimensions
        int viewW = gamebg.getWidth();
        int viewH = gamebg.getHeight();

        // Starting position
        int startX = (int) (img.getWidth() * 0.315);
        int startY = (int) (img.getHeight() * 0.257);

        // Position camera around the starting point
        variables.camX = startX - viewW / 2;
        variables.camY = startY - viewH / 2;

        // Initial car direction
        variables.angle = 0;

        // Reset game status
        gameLogic.gameOver = false;

        gamebg.repaint();

        // Start measuring race time
        gameLogic.startRaceTimer();

        // Start the game
        gameLoop.start();
    }
}
