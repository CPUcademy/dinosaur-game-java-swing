package game;

import javax.swing.*;

import game.spirits.Dinosaur;
import global_utilities.Constants;
import global_utilities.GlobalFunctions;

public class GameFrame extends JFrame {
    private Dinosaur dino;
    private GamePanel gamePanel;

    public GameFrame(int speed) {
        dino = new Dinosaur(Constants.DINO_START_X_AND_Y, Constants.DINO_START_X_AND_Y, speed);
        gamePanel = new GamePanel(dino);
        GlobalFunctions.setFrameSettings(this, gamePanel, "game");

        Timer timer = new Timer(10, e -> gamePanel.update());
        timer.start();
    }
}
