package menu;

import game.GameFrame;
import global_utilities.Constants;
import global_utilities.GlobalFunctions;
import global_utilities.Strings;
import ui_components.RoundedButton;

import javax.swing.*;

import static menu.MenuFunctions.getSpeed;

public class MenuFrame extends JFrame {
    public MenuFrame() {
        MenuPanel panel = new MenuPanel();
        GlobalFunctions.setFrameSettings(this, panel, "menu");
        JPanel container = GlobalFunctions.setupContainer(panel, getWidth() - 90, getHeight() - 140, this);

        MenuFunctions.setUpShortText(container, Strings.DINOSAURS, Constants.BIG_FONT_SIZE, 40, 0);
        GlobalFunctions.setupText(container, Strings.INFO, Constants.SMALL_FONT_SIZE, 70, 12);
        MenuFunctions.setUpShortText(container, Strings.ENEMY_SPEED, Constants.SMALL_FONT_SIZE, 290, 0);

        JTextField entryField = MenuFunctions.setUpEntryField(container);
        MenuFunctions.setUpWrongFormattingIndicator(entryField);
        RoundedButton roundedButton = GlobalFunctions.setupButton(container);
        roundedButton.addActionListener(e -> {
            int speed = getSpeed(entryField);
            if (speed > Constants.MIN_SPEED && speed <= Constants.MAX_SPEED) {
                this.dispose();
                new GameFrame(speed);
            }
        });
        container.add(roundedButton);
        setContentPane(panel);
        this.setVisible(true);
    }
}