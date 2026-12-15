package game2;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashSet;
import java.util.Set;
import javax.swing.*;
import static javax.swing.WindowConstants.*;

public class game2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setSize(1000, 1000);

        JLabel game = new JLabel();
        game.setBounds(100, 100, 100, 100);
        game.setOpaque(true);
        game.setBackground(Color.red);
        frame.add(game);

        Set<String> pressedKeys = new HashSet<>();
        JComponent root = frame.getRootPane();
        InputMap im = root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = root.getActionMap();

        String[] keys = {"W", "A", "S", "D"};
        for (String key : keys) {
            String pressName = "press_" + key;
            String releaseName = "release_" + key;

            im.put(KeyStroke.getKeyStroke("pressed " + key), pressName);
            im.put(KeyStroke.getKeyStroke("released " + key), releaseName);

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

        int speed = 6;
        Timer gameLoop = new Timer(16, e -> {
            int dx = 0;
            int dy = 0;

            if (pressedKeys.contains("W")) dy -= speed;
            if (pressedKeys.contains("S")) dy += speed;
            if (pressedKeys.contains("A")) dx -= speed;
            if (pressedKeys.contains("D")) dx += speed;

            if (dx != 0 || dy != 0) {
                game.setLocation(game.getX() + dx, game.getY() + dy);
            }
        });
        gameLoop.start();

        frame.setVisible(true);
    }
}