package game.spirits;

import global_utilities.Constants;

import javax.swing.*;
import java.awt.*;

public class SpiritUtilities {
    public static void setUpSpirit(int x, int y, int speed, String path, Spirit instance) {
        instance.setX(x);
        instance.setY(y);
        instance.setSpeed(speed);
        instance.setupImage(path);
        instance.image = new ImageIcon(instance.image.getImage().getScaledInstance(Constants.SPIRIT_WIDTH_AND_HEIGHT, Constants.SPIRIT_WIDTH_AND_HEIGHT, Image.SCALE_SMOOTH));
    }
}
