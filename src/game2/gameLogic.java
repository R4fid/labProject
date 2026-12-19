
package game2;

import java.awt.image.BufferedImage;
import java.util.Set;
import javax.swing.JOptionPane;

public class gameLogic {

    static boolean gameOver = false;

    static BufferedImage carImg;
    static BufferedImage track;

    // Race timer
    static long startTime;
    static long finishTime;

    // Initialize track and car
    public static boolean initializeTrack(
            BufferedImage img,
            BufferedImage car
    ) {

        if (img == null || car == null) {
            System.out.println("Images not found!");
            return false;
        }

        track = img;
        carImg = car;

        gameOver = false;

        return true;
    }

    // Start race timer
    public static void startRaceTimer() {

        startTime = System.nanoTime();
        finishTime = 0;

        gameOver = false;
    }

    // Check whether a pixel belongs to the gray road
    public static boolean isRoadPixel(int x, int y) {

        if (x < 0 || y < 0 ||
                x >= track.getWidth() ||
                y >= track.getHeight()) {

            return false;
        }

        int rgb = track.getRGB(x, y);

        int r = (rgb >> 16) & 0xff;
        int g = (rgb >> 8) & 0xff;
        int b = rgb & 0xff;

        return Math.abs(r - 89) <= 15
                && Math.abs(g - 90) <= 15
                && Math.abs(b - 99) <= 15;
    }

    // Detect the green finish line
    public static boolean isFinishPixel(int x, int y) {

        if (x < 0 || y < 0 ||
                x >= track.getWidth() ||
                y >= track.getHeight()) {

            return false;
        }

        int rgb = track.getRGB(x, y);

        int r = (rgb >> 16) & 0xff;
        int g = (rgb >> 8) & 0xff;
        int b = rgb & 0xff;

        return g > 100
                && g > r * 1.25
                && g > b * 1.10;
    }

    // Get car position on the original track
    private static double getCarX(int viewW) {
        return variables.camX + viewW / 2.0;
    }

    private static double getCarY(int viewH) {
        return variables.camY + viewH / 2.0;
    }

    // Count how many sampled points of the car are outside the gray road
    private static int countOutsideRoad(int viewW, int viewH) {

        double carX = getCarX(viewW);
        double carY = getCarY(viewH);

        double halfW = carImg.getWidth() * 0.45;
        double halfH = carImg.getHeight() * 0.45;

        double cos = Math.cos(variables.angle);
        double sin = Math.sin(variables.angle);

        int outsideCount = 0;

        for (int i = 0; i <= 20; i++) {

            for (int j = 0; j <= 12; j++) {

                double localX = -halfW
                        + (2 * halfW * i / 20.0);

                double localY = -halfH
                        + (2 * halfH * j / 12.0);

                // Rotate collision points
                double rotatedX = localX * cos - localY * sin;
                double rotatedY = localX * sin + localY * cos;

                int x = (int) Math.round(carX + rotatedX);
                int y = (int) Math.round(carY + rotatedY);

                if (!isRoadPixel(x, y)) {
                    outsideCount++;
                }
            }
        }

        return outsideCount;
    }

    // Check whether the car touches the finish line
    public static boolean hasReachedFinish(int viewW, int viewH) {

        double carX = getCarX(viewW);
        double carY = getCarY(viewH);

        double halfW = carImg.getWidth() * 0.45;
        double halfH = carImg.getHeight() * 0.45;

        double cos = Math.cos(variables.angle);
        double sin = Math.sin(variables.angle);

        for (int i = 0; i <= 20; i++) {

            for (int j = 0; j <= 12; j++) {

                double localX = -halfW
                        + (2 * halfW * i / 20.0);

                double localY = -halfH
                        + (2 * halfH * j / 12.0);

                double rotatedX = localX * cos - localY * sin;
                double rotatedY = localX * sin + localY * cos;

                int x = (int) Math.round(carX + rotatedX);
                int y = (int) Math.round(carY + rotatedY);

                if (isFinishPixel(x, y)) {
                    return true;
                }
            }
        }

        return false;
    }

    // Display race completion time
    private static void showRaceTime() {

        long elapsedNanos = finishTime - startTime;

        long elapsedMillis = elapsedNanos / 1_000_000;

        long minutes = elapsedMillis / 60000;
        long seconds = (elapsedMillis % 60000) / 1000;
        long milliseconds = elapsedMillis % 1000;

        String time = String.format(
                "%02d:%02d.%03d",
                minutes,
                seconds,
                milliseconds
        );

        JOptionPane.showMessageDialog(
                null,
                "CONGRATULATIONS!\n"
                + "You reached the finish line!\n\n"
                + "Your race time: " + time,
                "Race Completed",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Main game update
    public static void gameUpdate(
            Set<String> pressedKeys,
            double speed,
            int viewW,
            int viewH
    ) {

        if (gameOver) {
            return;
        }

        double dx = 0;
        double dy = 0;

        // WASD controls
        if (pressedKeys.contains("W")) {
            dy -= speed;
        }

        if (pressedKeys.contains("S")) {
            dy += speed;
        }

        if (pressedKeys.contains("A")) {
            dx -= speed;
        }

        if (pressedKeys.contains("D")) {
            dx += speed;
        }

        // No movement if no key is pressed
        if (dx == 0 && dy == 0) {
            return;
        }

        // Normalize diagonal movement
        if (dx != 0 && dy != 0) {
            dx /= Math.sqrt(2);
            dy /= Math.sqrt(2);
        }

        // Save previous position and direction
        int oldX = variables.camX;
        int oldY = variables.camY;

        double oldAngle = variables.angle;

        // Count how much of the car is already outside the road
        int oldOutsideCount = countOutsideRoad(viewW, viewH);

        // Rotate car toward the pressed direction
        variables.angle = Math.atan2(dy, dx);

        // Calculate candidate position
        int newX = oldX + (int) Math.round(dx);
        int newY = oldY + (int) Math.round(dy);

        // Try moving
        variables.camX = newX;
        variables.camY = newY;

        // Check finish line first
        if (hasReachedFinish(viewW, viewH)) {

            gameOver = true;

            finishTime = System.nanoTime();

            showRaceTime();

            return;
        }

        // Count points outside the road at the new position
        int newOutsideCount = countOutsideRoad(viewW, viewH);

        // Reject movement only if it makes the collision worse
        if (newOutsideCount > oldOutsideCount) {

            // Restore previous position
            variables.camX = oldX;
            variables.camY = oldY;

            // Keep the new angle so the car can turn
            // toward another direction.
        }
    }
}
