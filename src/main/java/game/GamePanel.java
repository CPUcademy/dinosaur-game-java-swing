package game;

import global_utilities.Constants;
import global_utilities.GlobalFunctions;

import javax.swing.*;
import java.awt.*;

import game.spirits.Dinosaur;

public class GamePanel extends JPanel {
    private Dinosaur dino;

    public GamePanel(Dinosaur dinosaur) {
        this.dino = dinosaur;
        setPreferredSize(new Dimension(Constants.GAME_WINDOW_WIDTH, Constants.GAME_WINDOW_HEIGHT));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(GlobalFunctions.backgroundImage, 0, 0, getWidth(), getHeight(), this);
        g.drawImage(dino.getImage().getImage(), dino.getX(), dino.getY(), this);
    }

    public void update() {
        dino.move();
        repaint();
    }
}
