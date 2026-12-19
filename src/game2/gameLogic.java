package game2;

import java.awt.image.BufferedImage;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class gameLogic {
<<<<<<< Updated upstream
    
    public static void gameUpdate(Set<String> pressedKeys, double speed){
        int dx = 0;
        int dy = 0;

        

        if (pressedKeys.contains("W")) {
            dy -= speed;
           // variables.angle = Math.toRadians(90);
=======

    // one flag per player: true = that player has finished the race
    static boolean[] gameOver = {false, false};

    static BufferedImage carImg;
    static BufferedImage track;

    // player 0 = WASD, player 1 = IJKL  (up, left, down, right)
    static final String[][] KEYS = {{"W", "A", "S", "D"}, {"I", "J", "K", "L"}};

    // Race timer (shared start, separate finish times)
    static long startTime;
    static long[] finishTime = {0, 0};
    static int finishedCount = 0;

    public static boolean initializeTrack(BufferedImage img, BufferedImage car) {

        if (img == null || car == null) {
            System.out.println("Images not found!");
            return false;
        }

        track = img;
        carImg = car;

        gameOver[0] = false;
        gameOver[1] = false;

        return true;
    }

    public static void startRaceTimer() {
        startTime = System.nanoTime();
        finishTime[0] = 0;
        finishTime[1] = 0;
        finishedCount = 0;
        gameOver[0] = false;
        gameOver[1] = false;
    }

    // Check whether a pixel belongs to the gray road
    public static boolean isRoadPixel(int x, int y) {

        if (x < 0 || y < 0 || x >= track.getWidth() || y >= track.getHeight()) {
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

        if (x < 0 || y < 0 || x >= track.getWidth() || y >= track.getHeight()) {
            return false;
        }

        int rgb = track.getRGB(x, y);

        int r = (rgb >> 16) & 0xff;
        int g = (rgb >> 8) & 0xff;
        int b = rgb & 0xff;

        return g > 100 && g > r * 1.25 && g > b * 1.10;
    }

    // Car position on the original track for player i
    private static double getCarX(int i, int viewW) {
        return variables.camX[i] + viewW / 2.0;
    }

    private static double getCarY(int i, int viewH) {
        return variables.camY[i] + viewH / 2.0;
    }

    // Count how many sampled points of player i's car are outside the gray road
    private static int countOutsideRoad(int i, int viewW, int viewH) {

        double carX = getCarX(i, viewW);
        double carY = getCarY(i, viewH);

        double halfW = carImg.getWidth() * 0.45;
        double halfH = carImg.getHeight() * 0.45;

        double cos = Math.cos(variables.angle[i]);
        double sin = Math.sin(variables.angle[i]);

        int outsideCount = 0;

        for (int a = 0; a <= 20; a++) {
            for (int b = 0; b <= 12; b++) {

                double localX = -halfW + (2 * halfW * a / 20.0);
                double localY = -halfH + (2 * halfH * b / 12.0);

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

    // Check whether player i's car touches the finish line
    public static boolean hasReachedFinish(int i, int viewW, int viewH) {

        double carX = getCarX(i, viewW);
        double carY = getCarY(i, viewH);

        double halfW = carImg.getWidth() * 0.45;
        double halfH = carImg.getHeight() * 0.45;

        double cos = Math.cos(variables.angle[i]);
        double sin = Math.sin(variables.angle[i]);

        for (int a = 0; a <= 20; a++) {
            for (int b = 0; b <= 12; b++) {

                double localX = -halfW + (2 * halfW * a / 20.0);
                double localY = -halfH + (2 * halfH * b / 12.0);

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

    // Display race completion time for one player
    private static void showRaceTime(int player, int place) {

        long elapsedMillis = (finishTime[player] - startTime) / 1_000_000;

        long minutes = elapsedMillis / 60000;
        long seconds = (elapsedMillis % 60000) / 1000;
        long milliseconds = elapsedMillis % 1000;

        String time = String.format("%02d:%02d.%03d", minutes, seconds, milliseconds);

        String result = (place == 1)
                ? "You finished first - YOU WIN!"
                : "You finished second.";

        JOptionPane.showMessageDialog(
                null,
                "Player " + (player + 1) + " reached the finish line!\n"
                + result + "\n\n"
                + "Race time: " + time,
                "Player " + (player + 1) + " finished",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Main game update for both players
    public static void gameUpdate(Set<String>[] pressedKeys, double speed, int[] viewW, int[] viewH) {

        for (int i = 0; i < 2; i++) {

            // a finished player stops; the other keeps racing
            if (gameOver[i]) {
                continue;
            }

            String[] k = KEYS[i];
            double dx = 0;
            double dy = 0;

            if (pressedKeys[i].contains(k[0])) dy -= speed;
            if (pressedKeys[i].contains(k[2])) dy += speed;
            if (pressedKeys[i].contains(k[1])) dx -= speed;
            if (pressedKeys[i].contains(k[3])) dx += speed;

            if (dx == 0 && dy == 0) {
                continue;
            }

            // Normalize diagonal movement
            if (dx != 0 && dy != 0) {
                dx /= Math.sqrt(2);
                dy /= Math.sqrt(2);
            }

            int oldX = variables.camX[i];
            int oldY = variables.camY[i];

            // Count how much of the car is already outside the road
            int oldOutsideCount = countOutsideRoad(i, viewW[i], viewH[i]);

            // Rotate car toward the pressed direction
            variables.angle[i] = Math.atan2(dy, dx);

            // Try moving
            variables.camX[i] = oldX + (int) Math.round(dx);
            variables.camY[i] = oldY + (int) Math.round(dy);

            // Check finish line first
            if (hasReachedFinish(i, viewW[i], viewH[i])) {

                gameOver[i] = true;
                finishTime[i] = System.nanoTime();
                finishedCount++;

                final int player = i;
                final int place = finishedCount;
                // show the dialog later so the other player's car keeps updating normally
                SwingUtilities.invokeLater(() -> showRaceTime(player, place));
                continue;
            }

            // Reject movement only if it makes the collision worse
            int newOutsideCount = countOutsideRoad(i, viewW[i], viewH[i]);

            if (newOutsideCount > oldOutsideCount) {
                variables.camX[i] = oldX;
                variables.camY[i] = oldY;
                // keep the new angle so the car can turn toward another direction
            }
>>>>>>> Stashed changes
        }
        if (pressedKeys.contains("S")) {
            dy += speed;
            //variables.angle = Math.toRadians(270);
        }
        if (pressedKeys.contains("A")) {
            dx -= speed;
            //variables.angle = Math.toRadians(180);
        }
        if (pressedKeys.contains("D")) {
            dx += speed;
            //variables.angle = Math.toRadians(0);
        }
        variables.angle = Math.atan2(dy,dx);

        variables.camX += dx;
        variables.camY += dy;
    }
<<<<<<< Updated upstream
        
    
=======
>>>>>>> Stashed changes
}
