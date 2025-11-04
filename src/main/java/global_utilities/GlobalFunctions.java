package global_utilities;

import javax.swing.*;
import java.awt.*;

public class GlobalFunctions {
    public static Image backgroundImage;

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

    public static boolean isAllDigits(String str) {
        if (str == null || str.isEmpty())
            return false;
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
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
}
