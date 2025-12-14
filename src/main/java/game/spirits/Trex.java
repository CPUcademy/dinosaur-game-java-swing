package game.spirits;

import global_utilities.Constants;

import javax.swing.*;
import java.util.Random;

public class Trex extends Spirit {
    private int dx;
    private int dy;

    public Trex() {
        this(0, 0, 5);
    }

    public Trex(int x, int y, int speed) {
        setUpSpirit(x, y, speed, "src/main/resources/trex.png");
        Random rand = new Random();
        dx = rand.nextBoolean() ? speed : -speed;
        dy = rand.nextBoolean() ? speed : -speed;
    }

    // Metoda klonująca do tworzenia nowej instancji - Prototype
    @Override
    public Trex clone() {
        Trex clonedTrex = new Trex(getX(), getY(), getSpeed());
        clonedTrex.dx = this.dx;
        clonedTrex.dy = this.dy;
        return clonedTrex;
    }

    public void move() {
        setX(getX() + dx);
        setY(getY() + dy);
        if (getX() <= 0 || getX() >= Constants.GAME_WINDOW_WIDTH - Constants.GAME_WINDOW_MARGIN_WIDTH) dx = -dx;
        if (getY() <= 0 || getY() >= Constants.GAME_WINDOW_HEIGHT - Constants.GAME_WINDOW_MARGIN_HEIGHT) dy = -dy;
    }

    @Override
    protected void setupImage(String path) {
        this.image = new ImageIcon(path);
    }
}