package game;

import javax.swing.*;
import game.spirits.Dinosaur;
import global_utilities.Constants;
import global_utilities.GlobalFunctions;

public class GameFrame extends JFrame {
    private final GamePanel gamePanel;
    public static boolean gameFrameOpened;

    public GameFrame(int speed) {
        gameFrameOpened = true;
        Dinosaur dino = Dinosaur.getInstance(Constants.DINO_START_X_AND_Y, Constants.DINO_START_X_AND_Y, 5);
        gamePanel = new GamePanel(dino, speed);
        GlobalFunctions.setFrameSettings(this, gamePanel, "game");
        Timer timer = new Timer(10, e -> { if (gameFrameOpened) gamePanel.update(); });
        timer.start();
    }
}