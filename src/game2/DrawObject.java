package game2;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

public class DrawObject extends JPanel {

    final BufferedImage img;
    final BufferedImage carImg;
<<<<<<< Updated upstream
    
    public DrawObject(BufferedImage img, BufferedImage carImg ) {
        this.img = img;
        this.carImg = carImg;
       
        
  
=======
    final int i; // which player this panel belongs to

    public DrawObject(BufferedImage img, BufferedImage carImg, int i) {
        this.img = img;
        this.carImg = carImg;
        this.i = i;
        setFocusable(true);
>>>>>>> Stashed changes
    }

    @Override
    protected void paintComponent(Graphics g) {

<<<<<<< Updated upstream
                // Clamp camera inside the image bounds so you don't scroll past edges
                int maxX = Math.max(0, img.getWidth() - viewW);
                int maxY = Math.max(0, img.getHeight() - viewH);
                variables.camX = Math.max(0, Math.min(variables.camX, maxX));
                variables.camY = Math.max(0, Math.min(variables.camY, maxY));

                // Draw only the visible slice [camX..camX+viewW, camY..camY+viewH] onto [0..viewW, 0..viewH]
                g.drawImage(
                    img,
                    0, 0, viewW, viewH,
                    variables.camX, variables.camY, variables.camX + viewW, variables.camY + viewH,
                    null
                );
                if (carImg != null) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.translate(viewW / 2.0, viewH / 2.0);
                    g2.rotate(variables.angle);
                    g2.drawImage(carImg, -carImg.getWidth() / 2, -carImg.getHeight() / 2, null);
                    g2.dispose();
                }
                
            }
=======
        super.paintComponent(g);

        int viewW = getWidth();
        int viewH = getHeight();

        if (viewW <= 0 || viewH <= 0) {
            return;
        }

        // Keep camera inside the track image
        int maxX = Math.max(0, img.getWidth() - viewW);
        int maxY = Math.max(0, img.getHeight() - viewH);

        variables.camX[i] = Math.max(0, Math.min(variables.camX[i], maxX));
        variables.camY[i] = Math.max(0, Math.min(variables.camY[i], maxY));

        // Draw the track
        g.drawImage(img, -variables.camX[i], -variables.camY[i], null);

        // Draw this player's car at the centre of the window
        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(viewW / 2.0, viewH / 2.0);
        g2.rotate(variables.angle[i]);
        g2.drawImage(carImg, -carImg.getWidth() / 2, -carImg.getHeight() / 2, null);
        g2.dispose();
    }
>>>>>>> Stashed changes
}
