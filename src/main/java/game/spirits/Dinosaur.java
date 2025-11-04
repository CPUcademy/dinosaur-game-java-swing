package game.spirits;

import javax.swing.ImageIcon;

public class Dinosaur extends Spirit {
    public Dinosaur(int x, int y, int speed) {
        SpiritUtilities.setUpSpirit(x, y, speed, "src/main/resources/dino.png", this);
    }

    @Override
    public void move() {
        moveX();
    }

    @Override
    protected void setupImage(String path) {
        this.image = new ImageIcon(path);
    }
}
