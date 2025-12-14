package game.spirits;

import javax.swing.ImageIcon;

public class Dinosaur extends Spirit {
    public Dinosaur(int x, int y, int speed) {
        setUpSpirit(x, y, speed, "src/main/resources/dino.png");
    }

    @Override
    protected void setupImage(String path) {
        this.image = new ImageIcon(path);
    }

    @Override
    public Spirit clone() { return null; }
    public void moveUp() { setY(getY() - getSpeed()); }
    public void moveDown() { setY(getY() + getSpeed()); }
    public void moveLeft() { setX(getX() - getSpeed()); }
    public void moveRight() { setX(getX() + getSpeed()); }
}