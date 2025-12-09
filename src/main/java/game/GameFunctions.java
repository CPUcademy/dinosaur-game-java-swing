package game;

import global_utilities.Strings;
import ui_components.RoundedButton;

import javax.swing.*;
import java.awt.*;

class GameFunctions {
    private GameFunctions() {} // zablokowanie tworzenia instancji

    protected static JDialog setupGameOverDialog(JPanel panel, GamePanel gamePanel) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(gamePanel), Strings.GAME_OVER, true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.getContentPane().add(panel);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(gamePanel);
        return dialog;
    }

    protected static void setupGameOverPanelValues(JPanel panel, JLabel label, RoundedButton restartButton, RoundedButton displayLeaderboardButton) {
        panel.add(Box.createVerticalStrut(20));
        panel.add(label);
        panel.add(Box.createVerticalStrut(40));
        panel.add(restartButton);
        panel.add(Box.createVerticalGlue());
        panel.add(displayLeaderboardButton);
    }
}
