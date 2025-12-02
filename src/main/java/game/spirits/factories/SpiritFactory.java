package game.spirits.factories;


import game.spirits.Spirit;

public abstract class SpiritFactory {
    public abstract Spirit createSpirit(int x, int y, int speed);
}
