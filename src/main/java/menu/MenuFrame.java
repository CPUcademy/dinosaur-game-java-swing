package menu;

import components.RoundedButton;
import components.RoundedPanel;
import components.RoundedTextField;
import game.GameFrame;
import utilities.Colors;
import utilities.Constants;
import utilities.GlobalFunctions;
import utilities.Strings;

import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {
    private RoundedTextField entryField;

    public MenuFrame() {
        MenuPanel panel = new MenuPanel();
        GlobalFunctions.setFrameSettings(this, panel, "menu");
        RoundedPanel container = setUpContentContainer(panel, getWidth() - 90, getHeight() - 140);

        setUpShortText(container, Strings.DINOSAURS, Constants.BIG_FONT_SIZE, 40, 0);
        setUpWrappedText(container, Strings.INFO,Constants.SMALL_FONT_SIZE, 70, 12);
        setUpShortText(container, Strings.ENEMY_SPEED, Constants.SMALL_FONT_SIZE, 290, 0);
        setUpEntryField(container);
        setUpPlayButton(container);

        setContentPane(panel);
        this.setVisible(true);
    }

    private void setUpEntryField(RoundedPanel container) {
        RoundedPanel entryFieldPanel = new RoundedPanel(15);
        entryFieldPanel.setBackground(GlobalFunctions.getColor(Colors.SlightlyTransparentWhite));
        int containerWidth = container.getWidth() - 190;
        entryFieldPanel.setBounds((container.getWidth() - containerWidth) / 2, 175, containerWidth, 30);
        entryFieldPanel.setLayout(new BorderLayout());

        entryField = new RoundedTextField();
        entryField.setFont(new Font("Arial", Font.PLAIN, 14));
        entryField.setForeground(GlobalFunctions.getColor(Colors.Black));

        setUpWrongFormattingIndicator();
        entryFieldPanel.add(entryField, BorderLayout.CENTER);
        container.add(entryFieldPanel);
    }

    private void setUpWrongFormattingIndicator() {
        Timer timer = new Timer(50, e -> entryField.setForeground(GlobalFunctions.getColor((getSpeed() > 0 && getSpeed() <= 10) || entryField.getText().isEmpty() ? Colors.Black : Colors.Red)));
        timer.setRepeats(false);
        entryField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                timer.restart();
            }
        });
    }

    private int getSpeed() {
        if (entryField != null) {
            String input = entryField.getText();
            if (GlobalFunctions.isAllDigits(input))
                return Integer.parseInt(input);
        }
        return 11;
    }

    private static void setUpShortText(RoundedPanel container, String text, int fontSize, int distanceFromTop, int paddingRight) {
        JLabel titleLabel = new JLabel(text, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, fontSize));
        titleLabel.setForeground(GlobalFunctions.getColor(Colors.White));
        titleLabel.setBounds(paddingRight, 13, container.getWidth(), distanceFromTop);
        container.add(titleLabel);
    }

    private static void setUpWrappedText(RoundedPanel container, String text, int fontSize, int distanceFromTop, int paddingRight) {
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

    private RoundedPanel setUpContentContainer(MenuPanel panel, int containerWidth, int containerHeight) {
        RoundedPanel container = new RoundedPanel(25);
        container.setBackground(GlobalFunctions.getColor(Colors.Gray));
        container.setBounds(((getWidth() - containerWidth) / 2) - 7, ((getHeight() - containerHeight) / 2) - 17, containerWidth, containerHeight);
        container.setLayout(null);
        panel.add(container);
        return container;
    }

    private void setUpPlayButton(RoundedPanel container) {
        RoundedButton roundedButton = new RoundedButton(Strings.PLAY, 0, 0);
        roundedButton.setSize(120, 40);
        int buttonX = (container.getWidth() - roundedButton.getWidth()) / 2;
        int buttonY = container.getHeight() - roundedButton.getHeight() - 20;
        roundedButton.setLocation(buttonX, buttonY);

        roundedButton.addActionListener(e -> {
            if(getSpeed() > 0 && getSpeed() <= 10) {
                dispose();
                new GameFrame();
            }
        });
        container.add(roundedButton);
    }
}
