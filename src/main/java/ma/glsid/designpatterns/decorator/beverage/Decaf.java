package ma.glsid.designpatterns.decorator.beverage;

public final class Decaf extends Beverage {
    public Decaf() {
        description = "Déca";
    }

    @Override
    public double cost() {
        return 8.00;
    }
}
