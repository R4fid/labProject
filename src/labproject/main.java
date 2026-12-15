package labproject;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;
import static javax.swing.WindowConstants.*;

public class main {
    public static void main(String[] args) {
        
        
        JLabel game = new JLabel();
        game.setBounds(100,100,100,100);
        game.setOpaque(true);
        game.setBackground(Color.red);
        
        
        
        Action upAction= new UpAction(game);
        Action downAction= new DownAction(game);
        Action leftAction= new LeftAction(game);
        Action rightAction= new RightAction(game);
        
        game.getInputMap().put(KeyStroke.getKeyStroke("W"),"up");
        game.getActionMap().put("up",upAction );
        game.getInputMap().put(KeyStroke.getKeyStroke("S"),"down");
        game.getActionMap().put("down",downAction );
        game.getInputMap().put(KeyStroke.getKeyStroke("A"),"left");
        game.getActionMap().put("left",leftAction );
        game.getInputMap().put(KeyStroke.getKeyStroke("D"),"right");
        game.getActionMap().put("right",rightAction );
        
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setSize(1000,1000);
        
        frame.add(game);
        
        frame.setVisible(true);
    }
    static class UpAction extends AbstractAction {
    
        private JLabel game;

        public UpAction(JLabel game) {
            this.game = game;
        }
        
        @Override
        public void actionPerformed (ActionEvent e){
            
            game.setLocation(game.getX(),game.getY()-10);
            System.out.println("up");
        }
    }
    static class DownAction extends AbstractAction {
    
        private JLabel game;

        public DownAction(JLabel game) {
            this.game = game;
        }
        @Override
        public void actionPerformed (ActionEvent e){
        
            game.setLocation(game.getX(),game.getY()+10);
            System.out.println("down");
        }
    }
    static class LeftAction extends AbstractAction {
    
        private JLabel game;

        public LeftAction(JLabel game) {
            this.game = game;
        }
        @Override
        public void actionPerformed (ActionEvent e){
        game.setLocation(game.getX()-10,game.getY());
            System.out.println("left");
        }
    }
    static class RightAction extends AbstractAction {
    
        private JLabel game;

        public RightAction(JLabel game) {
            this.game = game;
        }
        @Override
        public void actionPerformed (ActionEvent e){
        game.setLocation(game.getX()+10,game.getY());
            System.out.println("right");
        }
    }   
}

