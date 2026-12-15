package labproject;

import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class GameWindow extends JComponent{

    public GameWindow() {
    }
    
    
    
    public void paintComponent(Graphics g){
        
        Graphics2D g2 = (Graphics2D)g.create();
        
        
       
        
        try {
            // Place the graph's (0, 0) near the bottom-left of the frame
            double originX = 80;
            double originY = 650;
            g2.translate(originX, originY);
        
            
            //Rectangle2D.Double rec =new  Rectangle2D.Double(0,0,20,20);
            //g2.setColor(Color.black);
            //g2.draw(rec);
            
             grid grid = new grid(50);
             grid.displayGrid(g2);
            
            double scaleX = 10; // Horizontal spacing per step i
            double scaleY = 10; // Vertical pixel scale

            for (int i = 0; i < 50; i++) {
                double x = i * scaleX;

                // Baseline: 1=1, 2=2, 3=3... going UP (-y)
                double linearY = -(i * scaleY);

                // Curved series: 10 * sqrt(i) going UP (-y)
                double curveY = -(10 * Math.sqrt(i) * scaleY);

                Rectangle2D.Double r = new Rectangle2D.Double(x - 5, linearY - 5, 10, 10);
                Rectangle2D.Double r1 = new Rectangle2D.Double(x - 5, curveY - 5, 10, 10);

                g2.setColor(Color.BLUE);
                g2.fill(r);

                g2.setColor(Color.RED);
                g2.fill(r1);
            }
        }
        finally {
            g2.dispose();
        }
    }
}
