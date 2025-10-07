package game;

import utilities.GlobalFunctions;

import javax.swing.*;

public class GameFrame extends JFrame {
    public GameFrame() {
        GlobalFunctions.setFrameSettings(this, new GamePanel(), "game");
    }
}
