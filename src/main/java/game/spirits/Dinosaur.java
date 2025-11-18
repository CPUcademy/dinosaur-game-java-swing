package game.spirits;

import javax.swing.ImageIcon;

public class Dinosaur extends Spirit {
    public Dinosaur(int x, int y, int speed) {
        SpiritFunctions.setUpSpirit(x, y, speed, "src/main/resources/dino.png", this);
    }

    @Override
    protected void setupImage(String path) {
        this.image = new ImageIcon(path);
    }
    public void moveUp() { setY(getY() - getSpeed()); }
    public void moveDown() { setY(getY() + getSpeed()); }
    public void moveLeft() { setX(getX() - getSpeed()); }
    public void moveRight() { setX(getX() + getSpeed()); }
}