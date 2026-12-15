package labproject;

import java.awt.*;
import java.awt.geom.*;

public class grid {

    int count;
    public grid(int count) {
    
        this.count = count;
    }

    
public void displayGrid(Graphics2D g2){
    
    Line2D.Double[] line = new Line2D.Double[count];
    
    for(int i=0;i<count;i++){
        
    line[i]= new Line2D.Double(i*10,0,i*10,-400);
    g2.setColor(Color.BLACK);
    g2.draw(line[i]);
    }
    
    Line2D.Double[] linex = new Line2D.Double[count+20];
    
    for(int i=0;i<count+20;i++){
        
    linex[i]= new Line2D.Double(0,-i*10,400,-i*10);
    g2.setColor(Color.BLACK);
    g2.draw(linex[i]);
    }
    
}    
}
