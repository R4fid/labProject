package game2;

import java.util.Set;

public class gameLogic {
    
    public static void gameUpdate(Set<String> pressedKeys, double speed){
        int dx = 0;
        int dy = 0;

        

        if (pressedKeys.contains("W")) {
            dy -= speed;
           // variables.angle = Math.toRadians(90);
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
        
    
}
