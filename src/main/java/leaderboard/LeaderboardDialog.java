package leaderboard;

import global_utilities.Files;
import menu.MenuFrame;
import ui_components.RoundedButton;
import ui_components.RoundedPanel;
import ui_components.RoundedTextField;

import javax.swing.*;
import java.awt.*;

import javax.swing.*;
import java.awt.*;

public class LeaderboardDialog extends JDialog {
    private final Leaderboard leaderboard;
    private final JTextField nameField;
    private final JTextArea leaderboardArea;
    private final JButton submitScoreButton;
    private final JButton returnToMenuButton;
    private final int speed; // Store speed to use when adding score

    public LeaderboardDialog(Component parentComponent, Leaderboard leaderboard, int speed, int finalScore) {
        this.leaderboard = leaderboard;
        this.speed = speed; // Store the speed
        setTitle("Leaderboard");
        setSize(600, 400);
        setLayout(new BorderLayout());

        // Position the dialog above the current one using the parent component
        Window parent = SwingUtilities.getWindowAncestor(parentComponent);

        // Set the background color to gray
        getContentPane().setBackground(Color.LIGHT_GRAY);

        // Use RoundedPanel for styling
        RoundedPanel roundedPanel = new RoundedPanel(15);
        roundedPanel.setLayout(new BorderLayout());
        roundedPanel.setBackground(Color.LIGHT_GRAY); // Set rounded panel background for consistency

        nameField = new RoundedTextField();
        nameField.setPreferredSize(new Dimension(200, 30)); // Make the field bigger

        leaderboardArea = new JTextArea();
        leaderboardArea.setEditable(false);

        Files.loadScores(leaderboard, "scores.txt");
        // TODO DLACZEGO SPEED SIĘ NIE ZAPISUJE
        // Submit Score Button
        submitScoreButton = new RoundedButton("Submit Score", 0, 0);
        submitScoreButton.addActionListener(e -> {
            String playerName = nameField.getText();
            if (!playerName.trim().isEmpty()) {
                // Add score with name, speed, and final score
                leaderboard.addScore(playerName, finalScore); // Add score with name
                updateLeaderboardArea(); // Update display after adding score
                nameField.setText(""); // Clear the input field after submitting
                submitScoreButton.setEnabled(false); // Disable until next submission
                Files.saveScores("scores.txt");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a name.", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Return to Menu Button
        returnToMenuButton = new RoundedButton("Return to Menu", 0, 0);
        returnToMenuButton.addActionListener(e -> {
            this.dispose();
            SwingUtilities.invokeLater(MenuFrame::new);
        });

        // Set up UI components
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());
        inputPanel.add(new JLabel("Your Name:"));
        inputPanel.add(nameField);
        inputPanel.add(submitScoreButton); // Add submit button to input panel

        roundedPanel.add(inputPanel, BorderLayout.NORTH);
        roundedPanel.add(new JScrollPane(leaderboardArea), BorderLayout.CENTER);
        roundedPanel.add(returnToMenuButton, BorderLayout.SOUTH);

        add(roundedPanel);
        updateLeaderboardArea(); // Initialize the display
    }

    private void updateLeaderboardArea() {
        StringBuilder display = new StringBuilder();
        for (Leaderboard.ScoreEntry entry : leaderboard.getScores()) {
            display.append(entry.getName())
                    .append(" | Speed: ")
                    .append(speed) // Include speed in display
                    .append(" | Score: ")
                    .append(entry.getScore())
                    .append("\n");
        }
        leaderboardArea.setText(display.toString());
    }
}
