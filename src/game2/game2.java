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
        
         BufferedImage tempimg = null;
        try {
            tempimg = ImageIO.read(new File("track.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        final BufferedImage img = tempimg;
        
        BufferedImage tempCar = null;
        try {
        tempCar = ImageIO.read(new File("car.png"));
        } catch (IOException e) {
        e.printStackTrace();
        }
        final BufferedImage carImg = tempCar;

    
       final int[] cam = {0, 0};
        JPanel gamebg = new JPanel(){
        final double[] angle = {0.0};
        @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                int viewW = getWidth();
                int viewH = getHeight();

                // Clamp camera inside the image bounds so you don't scroll past edges
                int maxX = Math.max(0, img.getWidth() - viewW);
                int maxY = Math.max(0, img.getHeight() - viewH);
                cam[0] = Math.max(0, Math.min(cam[0], maxX));
                cam[1] = Math.max(0, Math.min(cam[1], maxY));

                // Draw only the visible slice [camX..camX+viewW, camY..camY+viewH] onto [0..viewW, 0..viewH]
                g.drawImage(
                    img,
                    0, 0, viewW, viewH,
                    cam[0], cam[1], cam[0] + viewW, cam[1] + viewH,
                    null
                );
                if (carImg != null) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.translate(viewW / 2.0, viewH / 2.0);
                    g2.rotate(angle[0]);
                    g2.drawImage(carImg, -carImg.getWidth() / 2, -carImg.getHeight() / 2, null);
                    g2.dispose();
                }
                
            }
        
        };
        
        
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
            int dx = 0;
            int dy = 0;

            if (pressedKeys.contains("W")) dy -= speed;
            if (pressedKeys.contains("S")) dy += speed;
            if (pressedKeys.contains("A")) dx -= speed;
            if (pressedKeys.contains("D")) dx += speed;

            if (dx != 0 || dy != 0) {
                cam[0] += dx;
                cam[1] += dy;
                gamebg.repaint();
            }
        });
        gameLoop.start();
        frame.setVisible(true);
    }   
        
        
        
      
    private static BufferedImage loadImage(String path) {
        try {
            File f = new File(path);
            if (f.exists()) {
                return ImageIO.read(f);
            }
        } catch (IOException ignored) {
        }

        int w = 2400, h = 1800;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setColor(new Color(30, 35, 45));
        g2.fillRect(0, 0, w, h);

        g2.setColor(Color.GRAY);
        for (int x = 0; x < w; x += 200) {
            g2.drawLine(x, 0, x, h);
            g2.drawString("X=" + x, x + 8, 20);
        }
        for (int y = 0; y < h; y += 200) {
            g2.drawLine(0, y, w, y);
            g2.drawString("Y=" + y, 8, y + 35);
        }
        g2.dispose();
        return img;
    }

}  
    
