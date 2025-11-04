package game.spirits;

import javax.swing.*;
import java.awt.*;

public class DinosaurPanel extends JPanel {
    private Dinosaur dinosaur;

    public DinosaurPanel(Dinosaur dinosaur) {
        this.dinosaur = dinosaur;
        setPreferredSize(new Dimension(50, 60));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ImageIcon dinoImage = dinosaur.getImage();
        g.drawImage(dinoImage.getImage(), dinosaur.getX(), dinosaur.getY(), this);
    }
}
