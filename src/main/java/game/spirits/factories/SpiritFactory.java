package game.spirits.factories;
import game.spirits.Spirit;

public interface SpiritFactory<T extends Spirit> {
    T createSpirit(int x, int y, int speed);
}
