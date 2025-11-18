package game;

import global_utilities.Colors;
import global_utilities.GlobalFunctions;
import global_utilities.Strings;
import ui_components.RoundedButton;
import ui_components.RoundedPanel;

import javax.swing.*;
import java.awt.*;

class GameFunctions {
    protected static JDialog setupGameOverDialog(RoundedPanel panel, GamePanel gamePanel) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(gamePanel), Strings.GAME_OVER, true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.getContentPane().add(panel);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(gamePanel);
        return dialog;
    }

    protected static void setupGameOverPanelValues(RoundedPanel panel, JLabel label, RoundedButton restartButton) {
        panel.add(Box.createVerticalStrut(20));
        panel.add(label);
        panel.add(Box.createVerticalStrut(40));
        panel.add(restartButton);
        panel.add(Box.createVerticalGlue());
    }

    protected static RoundedPanel setupGameOverPanel() {
        RoundedPanel panel = new RoundedPanel(20);
        panel.setBackground(GlobalFunctions.getColor(Colors.Gray));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        return panel;
    }

    protected static RoundedButton setupRestartButton() {
        RoundedButton restartButton = new RoundedButton(Strings.RESTART, 15, 0);
        restartButton.setSize(120, 40);
        restartButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        return restartButton;
    }

    protected static JLabel setupGameOverText(int score) {
        JLabel label = new JLabel(Strings.GAME_OVER + Strings.FINAL_SCORE + score, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(GlobalFunctions.getColor(Colors.White));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }
}
