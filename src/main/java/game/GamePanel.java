package game;

import utilities.GlobalFunctions;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public GamePanel() {
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(GlobalFunctions.backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
