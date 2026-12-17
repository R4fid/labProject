package game2;

import java.util.Set;

public class gameLogic {
    
    public static void gameUpdate(Set<String>[] pressedKeys, double speed){
        
        for(int i=0;i<2;i++){
            
            int dx = 0;
            int dy = 0;

            if (pressedKeys[i].contains("W")|| pressedKeys[i].contains("I"))   dy -= speed;
            if (pressedKeys[i].contains("S")|| pressedKeys[i].contains("K")) dy += speed;
            if (pressedKeys[i].contains("A")|| pressedKeys[i].contains("J") )  dx -= speed;
            if (pressedKeys[i].contains("D")|| pressedKeys[i].contains("L"))  dx += speed;
            
            if (dx != 0 || dy != 0){
            variables.angle[i] = Math.atan2(dy,dx);

             variables.camX[i] += dx;
             variables.camY[i] += dy;
           }
            
        }
    }
    
}
