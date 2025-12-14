package game;

import javax.swing.*;
import game.spirits.Dinosaur;
import global_utilities.Constants;
import global_utilities.GlobalFunctions;
import leaderboard.strategies.DescendingScoreStrategy;
import leaderboard.Leaderboard;

public class GameFrame extends JFrame {
    private final GamePanel gamePanel;
    public static boolean gameFrameOpened;

    public GameFrame(int speed) {
        gameFrameOpened = true;
        Dinosaur dino = new Dinosaur(Constants.DINO_START_X_AND_Y, Constants.DINO_START_X_AND_Y, 5);
        Leaderboard leaderboard = new Leaderboard(new DescendingScoreStrategy());

        gamePanel = new GamePanel(dino, speed, leaderboard);
        GlobalFunctions.setFrameSettings(this, gamePanel, "game");
        Timer timer = new Timer(10, e -> { if (gameFrameOpened) gamePanel.update(); });
        timer.start();
    }
}