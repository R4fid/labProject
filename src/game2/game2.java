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
    
    public static void main(String[] args) {
        
        final BufferedImage img = Assets.load("track.png");
        final BufferedImage carImg = Assets.load("car.png");

        DrawObject[] gamebg = new DrawObject[2];
            
        JFrame[] frame = new JFrame[2];
        
        Set<String>[] pressedKeys = new HashSet[2];
        
        JComponent[]root= new JComponent[2];
        InputMap[] im = new InputMap[2];
        ActionMap[] am = new ActionMap[2];
        String[][] keys = {{"W", "A", "S", "D"},{"I","J","K","L"}};
        
        for(int i=0;i<2;i++){
            gamebg[i] = new DrawObject(img,carImg,i);
            
            frame[i] = new JFrame();
            frame[i].setDefaultCloseOperation(EXIT_ON_CLOSE);
            frame[i].setBounds(i*400,0,400,400);
            frame[i].add(gamebg[i]);
            
            root[i] = frame[i].getRootPane();
            im[i] = root[i].getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
            am[i] = root[i].getActionMap();
            
            for(int p=0;p<2;p++){
                final int player =p;
                for (String key : keys[p]) {
                    String pressName = "p"+player+"press_" + key;
                    String releaseName ="p"+player+ "release_" + key;
                    pressedKeys[i] = new HashSet<>();
                    im[i].put(KeyStroke.getKeyStroke("pressed " + key), pressName);
                    im[i].put(KeyStroke.getKeyStroke("released " + key), releaseName);

                    am[i].put(pressName, new AbstractAction() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            pressedKeys[player].add(key);
                        }
                    });

                    am[i].put(releaseName, new AbstractAction() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            pressedKeys[player].remove(key);
                        }
                    });
                }
            }
        }

        int speed = 6;
        Timer gameLoop = new Timer(16, e -> {
            
            gameLogic.gameUpdate(pressedKeys, speed);
            
            for(int i=0;i<2;i++){
            gamebg[i].repaint();
            }

        });
        gameLoop.start();
        
        frame[0].setVisible(true);
        frame[1].setVisible(true);
    }   
        
}  
    
