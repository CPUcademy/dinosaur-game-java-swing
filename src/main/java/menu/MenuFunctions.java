package menu;

import ui_components.RoundedButton;
import ui_components.RoundedPanel;
import ui_components.RoundedTextField;
import game.GameFrame;
import global_utilities.Colors;
import global_utilities.Constants;
import global_utilities.GlobalFunctions;
import global_utilities.Strings;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("SameParameterValue")
class MenuFunctions {
    protected static JPanel setUpContentContainer(MenuPanel panel, int containerWidth, int containerHeight, JFrame frame) {
        JPanel container = new RoundedPanel(25);
        container.setBackground(GlobalFunctions.getColor(Colors.Gray));
        container.setBounds(((frame.getWidth() - containerWidth) / 2) - 7, ((frame.getHeight() - containerHeight) / 2) - 17, containerWidth, containerHeight);
        container.setLayout(null);
        panel.add(container);
        return container;
    }

    private static boolean isAllDigits(String str) {
        if (str == null || str.isEmpty())
            return false;
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    protected static void setUpShortText(JPanel container, String text, int fontSize, int distanceFromTop, int paddingRight) {
        JLabel titleLabel = new JLabel(text, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, fontSize));
        titleLabel.setForeground(GlobalFunctions.getColor(Colors.White));
        titleLabel.setBounds(paddingRight, 13, container.getWidth(), distanceFromTop);
        container.add(titleLabel);
    }

    protected static void setUpWrappedText(JPanel container, String text, int fontSize, int distanceFromTop, int paddingRight) {
        JTextArea textArea = new JTextArea(text);
        textArea.setFont(new Font("Arial", Font.PLAIN, fontSize));
        textArea.setForeground(GlobalFunctions.getColor(Colors.White));
        textArea.setOpaque(false);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBounds(paddingRight, distanceFromTop, container.getWidth() - paddingRight - 6, 100);
        container.add(textArea);
    }

    protected static JTextField setUpEntryField(JPanel container) {
        JPanel entryFieldPanel = new RoundedPanel(15);
        entryFieldPanel.setBackground(GlobalFunctions.getColor(Colors.SlightlyTransparentWhite));
        int containerWidth = container.getWidth() - 190;
        entryFieldPanel.setBounds((container.getWidth() - containerWidth) / 2, 175, containerWidth, 30);
        entryFieldPanel.setLayout(new BorderLayout());

        JTextField entryField = new RoundedTextField();
        entryField.setFont(new Font("Arial", Font.PLAIN, 14));
        entryField.setForeground(GlobalFunctions.getColor(Colors.Black));

        entryFieldPanel.add(entryField, BorderLayout.CENTER);
        container.add(entryFieldPanel);
        return entryField;
    }

    protected static void setUpWrongFormattingIndicator(JTextField entryField) {
        Timer timer = new Timer(50, e -> {
            int speed = getSpeed(entryField);
            entryField.setForeground(GlobalFunctions.getColor((speed > Constants.MIN_SPEED && speed <= Constants.MAX_SPEED) || entryField.getText().isEmpty() ? Colors.Black : Colors.Red));
        });
        timer.setRepeats(false);
        entryField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                timer.restart();
            }
        });
    }

    private static int getSpeed(JTextField entryField) {
        if (entryField != null) {
            String input = entryField.getText();
            if (isAllDigits(input))
                return Integer.parseInt(input);
        }
        return 11;
    }

    protected static void setUpPlayButton(JPanel container, JTextField entryField, JFrame frame) {
        JButton roundedButton = new RoundedButton(Strings.PLAY, 0, 0);
        roundedButton.setSize(120, 40);
        int buttonX = (container.getWidth() - roundedButton.getWidth()) / 2;
        int buttonY = container.getHeight() - roundedButton.getHeight() - 20;
        roundedButton.setLocation(buttonX, buttonY);

        roundedButton.addActionListener(e -> {
            int speed = getSpeed(entryField);
            if (speed > Constants.MIN_SPEED && speed <= Constants.MAX_SPEED) {
                frame.dispose();
                new GameFrame(speed);
            }
        });
        container.add(roundedButton);
    }
}