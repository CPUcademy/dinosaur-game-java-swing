package global_utilities;

import menu.MenuPanel;
import ui_components.RoundedButton;
import ui_components.RoundedPanel;

import javax.swing.*;
import java.awt.*;

public class GlobalFunctions {
    public static Image backgroundImage;
    private GlobalFunctions() {} // blocking the creation of an instance

    public static void setFrameSettings(JFrame frame, JPanel panel, String size) {
        backgroundImage = new ImageIcon("src/main/resources/forest.jpg").getImage();
        frame.setTitle(Strings.DINOSAURS);
        Image iconImage = new ImageIcon("src/main/resources/dino.png").getImage();
        frame.setIconImage(iconImage);

        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        panel.setLayout(null);
        frame.setSize(size.equals("game") ? Constants.GAME_WINDOW_WIDTH : Constants.MENU_WINDOW_WIDTH, size.equals("game") ? Constants.GAME_WINDOW_HEIGHT : Constants.MENU_WINDOW_HEIGHT);
        frame.setLocation(size.equals("game") ? Constants.GAME_WINDOW_LOCATION_X : Constants.MENU_WINDOW_LOCATION_X, size.equals("game") ? Constants.GAME_WINDOW_LOCATION_Y : Constants.MENU_WINDOW_LOCATION_Y);
        frame.setVisible(true);
    }

    public static Color getColor(Colors x) {
        return switch(x) {
            case Green -> new Color(0, 150, 0);
            case DarkGreen -> new Color(0, 100, 0);
            case Gray -> new Color(110, 110, 110);
            case SlightlyTransparentWhite -> new Color(255, 255, 255, 200);
            case FocusedEntryText -> new Color(220, 220, 220);
            case NotFocusedEntryText -> new Color(240, 240, 240);
            case White -> Color.WHITE;
            case Black -> Color.BLACK;
            case Red -> Color.RED;
        };
    }

    public static JPanel setupContainer(MenuPanel panel, int containerWidth, int containerHeight, JFrame frame) {
        JPanel container = new RoundedPanel(25);
        container.setBackground(GlobalFunctions.getColor(Colors.Gray));
        container.setBounds(((frame.getWidth() - containerWidth) / 2) - 7, ((frame.getHeight() - containerHeight) / 2) - 17, containerWidth, containerHeight);
        container.setLayout(null);
        panel.add(container);
        return container;
    }

    public static JPanel setupContainer() {
        JPanel panel = new JPanel();
        panel.setBackground(GlobalFunctions.getColor(Colors.Gray));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        return panel;
    }

    public static RoundedButton setupButton(String text, int x, int y) {
        RoundedButton roundedButton = new RoundedButton(text, x, y);
        roundedButton.setSize(120, 40);
        roundedButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        return roundedButton;
    }

    public static RoundedButton setupButton(JPanel container) {
        RoundedButton roundedButton = new RoundedButton(Strings.PLAY, 0, 0);
        roundedButton.setSize(120, 40);
        int buttonX = (container.getWidth() - roundedButton.getWidth()) / 2;
        int buttonY = container.getHeight() - roundedButton.getHeight() - 20;
        roundedButton.setLocation(buttonX, buttonY);
        return roundedButton;
    }

    public static JLabel setupText(int score) {
        JLabel label = new JLabel(Strings.GAME_OVER + Strings.FINAL_SCORE + score, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(GlobalFunctions.getColor(Colors.White));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    public static void setupText(JPanel container, String text, int fontSize, int distanceFromTop, int paddingRight) {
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
}