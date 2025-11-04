package game.spirits;

import global_utilities.Constants;

import javax.swing.*;

public abstract class Spirit {
    private int x;
    private int y;
    private int speed;
    protected ImageIcon image;

    abstract void setupImage(String path);
    abstract void move();

    public int getX() {
        return x;
    }

    protected void setX(int x) {
        this.x = Math.min(x, Constants.GAME_WINDOW_WIDTH);
    }

    public int getY() {
        return y;
    }

    protected void setY(int y) {
        this.y = Math.min(y, Constants.GAME_WINDOW_HEIGHT);
    }

    public int getSpeed() {
        return speed;
    }

    protected void setSpeed(int speed) {
        this.speed = speed > Constants.MIN_SPEED && speed <= Constants.MAX_SPEED ? speed : Constants.MAX_SPEED;
    }

    protected void moveX() {
        setX(getX() + getSpeed());
    }

    protected void moveY() {
        setY(getY() + getSpeed());
    }

    public ImageIcon getImage() {
        return image;
    }
}
