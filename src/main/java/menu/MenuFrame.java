package menu;

import game.GameFrame;
import global_utilities.Colors;
import global_utilities.Constants;
import global_utilities.GlobalFunctions;
import global_utilities.Strings;
import ui_components.RoundedButton;
import ui_components.RoundedPanel;
import ui_components.RoundedTextField;

import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {
    public MenuFrame() {
        MenuPanel panel = new MenuPanel();
        GlobalFunctions.setFrameSettings(this, panel, "menu");
        JPanel container = GlobalFunctions.setupContainer(panel, getWidth() - 90, getHeight() - 140, this);

        setUpShortText(container, Strings.DINOSAURS, Constants.BIG_FONT_SIZE, 40);
        GlobalFunctions.setupText(container, Strings.INFO, Constants.SMALL_FONT_SIZE, 70, 12);
        setUpShortText(container, Strings.ENEMY_SPEED, Constants.SMALL_FONT_SIZE, 290);
        setupWidgets(container, panel, this);

        this.setVisible(true);
    }

    private static void setUpShortText(JPanel container, String text, int fontSize, int distanceFromTop) {
        JLabel titleLabel = new JLabel(text, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, fontSize));
        titleLabel.setForeground(GlobalFunctions.getColor(Colors.White));
        titleLabel.setBounds(0, 13, container.getWidth(), distanceFromTop);
        container.add(titleLabel);
    }

    private static JTextField setUpEntryField(JPanel container) {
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

    private static RoundedButton setupRoundedButton(MenuFrame m, JPanel container, JTextField entryField) {
        RoundedButton roundedButton = GlobalFunctions.setupButton(container);
        roundedButton.addActionListener(e -> {
            int speed = getSpeed(entryField);
            if (speed > Constants.MIN_SPEED && speed <= Constants.MAX_SPEED) {
                m.dispose();
                new GameFrame(speed);
            }
        });
        return roundedButton;
    }

    private static void setUpWrongFormattingIndicator(JTextField entryField) {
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

    private static void setupWidgets(JPanel container, MenuPanel panel, MenuFrame menuFrame) {
        JTextField entryField = setUpEntryField(container);
        setUpWrongFormattingIndicator(entryField);
        RoundedButton roundedButton = setupRoundedButton(menuFrame, container, entryField);
        container.add(roundedButton);
        menuFrame.setContentPane(panel);
    }

    private static boolean isAllDigits(String str) {
        if (str == null || str.isEmpty())
            return false;
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) { return false; }
    }

    private static int getSpeed(JTextField entryField) {
        if (entryField != null) {
            String input = entryField.getText();
            if (isAllDigits(input))
                return Integer.parseInt(input);
        }
        return 11;
    }
}