package game.spirits.factories;

import game.spirits.Trex;

// Prototype Factory
public class TrexFactory implements SpiritFactory<Trex> {
    private final Trex prototype;

    public TrexFactory(Trex prototype) {
        this.prototype = prototype;
    }

    @Override
    public Trex createSpirit(int x, int y, int speed) {
        Trex newTrex = prototype.clone(); // cloning the prototype
        newTrex.setX(x);
        newTrex.setY(y);
        newTrex.randomizeDirection();
        newTrex.setSpeed(speed);
        return newTrex;
    }
}
