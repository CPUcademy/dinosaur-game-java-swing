package game.spirits.factories;

import game.spirits.Spirit;
import game.spirits.Trex;

// Prototype Factory
public class TrexFactory extends SpiritFactory {
    private final Trex prototype;

    public TrexFactory(Trex prototype) {
        this.prototype = prototype;
    }

    @Override
    public Spirit createSpirit(int x, int y, int speed) {
        Trex newTrex = prototype.clone(); // cloning the prototype
        newTrex.setX(x);
        newTrex.setY(y);
        newTrex.setSpeed(speed);
        return newTrex;
    }
}
