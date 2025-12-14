package game.spirits;

import global_utilities.Constants;

import javax.swing.*;
import java.awt.*;

public abstract class Spirit {
    private int x;
    private int y;
    private int speed;
    protected ImageIcon image;

    public void setX(int x) {
        this.x = Math.max(Constants.GAME_WINDOW_MARGIN_WIDTH_2, Math.min(x, Constants.GAME_WINDOW_WIDTH - Constants.GAME_WINDOW_MARGIN_WIDTH));
    }

    public void setY(int y) {
        this.y = Math.max(Constants.GAME_WINDOW_MARGIN_HEIGHT_2, Math.min(y, Constants.GAME_WINDOW_HEIGHT - Constants.GAME_WINDOW_MARGIN_HEIGHT));
    }

    public void setSpeed(int speed) {
        this.speed = speed > Constants.MIN_SPEED && speed <= Constants.MAX_SPEED ? speed : Constants.MAX_SPEED;
    }

    void setUpSpirit(int x, int y, int speed, String path) {
        setX(x);
        setY(y);
        setSpeed(speed);
        setupImage(path);
        image = new ImageIcon(image.getImage().getScaledInstance(Constants.SPIRIT_WIDTH_AND_HEIGHT, Constants.SPIRIT_WIDTH_AND_HEIGHT, Image.SCALE_SMOOTH));
    }

    abstract void setupImage(String path);
    public abstract Spirit clone();
    public int getX() { return x; }
    public int getY() { return y; }
    public int getSpeed() { return speed; }
    public ImageIcon getImage() { return image; }
}