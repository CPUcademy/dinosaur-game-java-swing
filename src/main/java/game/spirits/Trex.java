package game.spirits;

import global_utilities.Constants;

import javax.swing.*;
import java.util.Random;

public class Trex extends Spirit {
    private static final Random rand = new Random();
    private int dx;
    private int dy;

    public Trex() {
        this(0, 0, 5);
    }

    public Trex(int x, int y, int speed) {
        setUpSpirit(x, y, speed, "src/main/resources/trex.png");
        randomizeDirection();
    }

    private Trex(Trex prototype) {
        setX(prototype.getX());
        setY(prototype.getY());
        setSpeed(prototype.getSpeed());
        image = prototype.image;
        dx = prototype.dx;
        dy = prototype.dy;
    }

    public void randomizeDirection() {
        dx = rand.nextBoolean() ? 1 : -1;
        dy = rand.nextBoolean() ? 1 : -1;
    }

    // A cloning method used to create a new object - Prototype
    @Override
    public Trex clone() {
        return new Trex(this);
    }

    public void move() {
        setX(getX() + dx * getSpeed());
        setY(getY() + dy * getSpeed());
        if (getX() <= 0 || getX() >= Constants.GAME_WINDOW_WIDTH - Constants.GAME_WINDOW_MARGIN_WIDTH) dx = -dx;
        if (getY() <= 0 || getY() >= Constants.GAME_WINDOW_HEIGHT - Constants.GAME_WINDOW_MARGIN_HEIGHT) dy = -dy;
    }

    @Override
    protected void setupImage(String path) {
        this.image = new ImageIcon(path);
    }
}