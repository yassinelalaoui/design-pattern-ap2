package ma.glsid.designpatterns.decorator.beverage;

import java.util.Objects;

/** Décorateur abstrait : il est lui-même une boisson et en enveloppe une autre. */
public abstract class CondimentDecorator extends Beverage {
    protected final Beverage beverage;

    protected CondimentDecorator(Beverage beverage) {
        this.beverage = Objects.requireNonNull(beverage, "beverage ne peut pas être null");
    }
}
