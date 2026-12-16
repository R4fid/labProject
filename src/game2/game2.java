package game2;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import javax.imageio.ImageIO;
import javax.swing.*;
import static javax.swing.WindowConstants.*;

public class game2 {
    
    public static void main(String[] args) throws IOException{
        
        final BufferedImage img = Assets.load("track.png");
        final BufferedImage carImg = Assets.load("car.png");

        
        DrawObject gamebg = new DrawObject(img,carImg);
            
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.add(gamebg);

        
        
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
            gameLogic.gameUpdate(pressedKeys, speed);
            System.out.println("camx=" +variables.camX);
            System.out.println("camy=" +variables.camY);
            gamebg.repaint();
        });
        gameLoop.start();
        
        frame.setVisible(true);
    }   
        
}  
    
