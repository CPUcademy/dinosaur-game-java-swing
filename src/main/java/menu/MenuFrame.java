package menu;

import global_utilities.Constants;
import global_utilities.GlobalFunctions;
import global_utilities.Strings;

import javax.swing.*;

public class MenuFrame extends JFrame {
    private JTextField entryField;

    public MenuFrame() {
        MenuPanel panel = new MenuPanel();
        GlobalFunctions.setFrameSettings(this, panel, "menu");
        JPanel container = MenuFunctions.setUpContentContainer(panel, getWidth() - 90, getHeight() - 140, this);

        MenuFunctions.setUpShortText(container, Strings.DINOSAURS, Constants.BIG_FONT_SIZE, 40, 0);
        MenuFunctions.setUpWrappedText(container, Strings.INFO, Constants.SMALL_FONT_SIZE, 70, 12);
        MenuFunctions.setUpShortText(container, Strings.ENEMY_SPEED, Constants.SMALL_FONT_SIZE, 290, 0);

        entryField = MenuFunctions.setUpEntryField(container);
        MenuFunctions.setUpWrongFormattingIndicator(entryField);
        MenuFunctions.setUpPlayButton(container, entryField, this);

        setContentPane(panel);
        this.setVisible(true);
    }
}