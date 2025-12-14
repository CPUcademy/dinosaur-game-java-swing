package leaderboard;

import global_utilities.Files;
import global_utilities.Strings;
import menu.MenuFrame;
import ui_components.RoundedButton;
import ui_components.RoundedPanel;
import ui_components.RoundedTextField;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;

import java.util.Objects;

public class LeaderboardDialog extends JDialog {
    private final Leaderboard leaderboard;
    private final JTextField nameField;
    private final JTextArea leaderboardArea;
    private final JButton submitScoreButton;

    public LeaderboardDialog(Leaderboard leaderboard, int speed, int finalScore) {
        this.leaderboard = leaderboard;
        String fileName = "scores.txt";
        setupWindowView();

        getContentPane().setBackground(Color.LIGHT_GRAY);
        RoundedPanel roundedPanel = new RoundedPanel(15);
        roundedPanel.setLayout(new BorderLayout());
        roundedPanel.setBackground(Color.LIGHT_GRAY);

        nameField = new RoundedTextField();
        nameField.setPreferredSize(new Dimension(200, 30));
        leaderboardArea = new JTextArea();
        leaderboardArea.setEditable(false);

        submitScoreButton = setupSubmitScoreButton(leaderboard, speed, finalScore, fileName);
        JButton returnToMenuButton = setupReturnToMenuButton();
        setupInputPanel(roundedPanel, returnToMenuButton);
        updateLeaderboardArea();
    }

    private void setupWindowView() {
        setTitle(Strings.LEADERBOARD);
        setSize(600, 400);
        setLayout(new BorderLayout());
        try {
            Image icon = ImageIO.read(Objects.requireNonNull(getClass().getResource("/dino.png")));
            setIconImage(icon);
        } catch (Exception ignored) {}
    }

    private JButton setupSubmitScoreButton(Leaderboard leaderboard, int speed, int finalScore, String fileName) {
        final JButton submitScoreButton;
        Files.loadScores(leaderboard, fileName);
        submitScoreButton = new RoundedButton(Strings.SUBMIT_SCORE, 0, 0);
        submitScoreButton.addActionListener(e -> {
            String playerName = nameField.getText();
            if (!playerName.trim().isEmpty()) {
                this.leaderboard.scoreStrategy.addScore(this.leaderboard, playerName, finalScore, speed);
                updateLeaderboardArea();
                nameField.setText("");
                submitScoreButton.setEnabled(false);
                Files.saveScores(fileName);
            } else
                JOptionPane.showMessageDialog(this, Strings.ENTER_A_NICKNAME, Strings.WARNING, JOptionPane.WARNING_MESSAGE);
        });
        return submitScoreButton;
    }

    private JButton setupReturnToMenuButton() {
        JButton returnToMenuButton = new RoundedButton(Strings.RETURN_TO_MENU, 0, 0);
        returnToMenuButton.addActionListener(e -> {
            this.dispose();
            SwingUtilities.invokeLater(MenuFrame::new);
        });
        return returnToMenuButton;
    }

    private void setupInputPanel(RoundedPanel roundedPanel, JButton returnToMenuButton) {
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());
        inputPanel.add(new JLabel(Strings.NICKNAME));
        inputPanel.add(nameField);
        inputPanel.add(submitScoreButton);
        roundedPanel.add(inputPanel, BorderLayout.NORTH);
        roundedPanel.add(new JScrollPane(leaderboardArea), BorderLayout.CENTER);
        roundedPanel.add(returnToMenuButton, BorderLayout.SOUTH);
        add(roundedPanel);
    }

    private void updateLeaderboardArea() {
        StringBuilder display = new StringBuilder();
        for (ScoreEntry entry : leaderboard.getScores())
            display.append(entry.name()).append(Strings.SPEED).append(entry.speed()).append(Strings.RESULT).append(entry.score()).append("\n");
        leaderboardArea.setText(display.toString());
    }
}