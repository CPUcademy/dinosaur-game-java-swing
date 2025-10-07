package menu;

import components.RoundedButton;
import utilities.GlobalFunctions;

import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {
    public MenuFrame() {
        MenuPanel panel = new MenuPanel();
        GlobalFunctions.setFrameSettings(this, panel, "menu");

        int buttonWidth = 120;
        int buttonHeight = 42;
        RoundedButton roundedButton = new RoundedButton("Click Me", (getWidth() - buttonWidth) / 2, (getHeight() - buttonHeight) / 2);
        roundedButton.setSize(buttonWidth, buttonHeight);

        roundedButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Button Clicked!");
        });

        panel.add(roundedButton);
        setContentPane(panel);

        this.setVisible(true);
    }
}
