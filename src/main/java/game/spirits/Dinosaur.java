package game.spirits;

import javax.swing.ImageIcon;

// Singleton
public class Dinosaur extends Spirit {
    private static Dinosaur instance;

    // Prywatny konstruktor blokujący tworzenie instancji
    private Dinosaur(int x, int y, int speed) {
        SpiritFunctions.setUpSpirit(x, y, speed, "src/main/resources/dino.png", this);
    }

    // Metoda zapewniająca dostęp do instancji klasy
    public static synchronized Dinosaur getInstance(int x, int y, int speed) {
        if (instance == null)
            instance = new Dinosaur(x, y, speed);
        return instance;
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