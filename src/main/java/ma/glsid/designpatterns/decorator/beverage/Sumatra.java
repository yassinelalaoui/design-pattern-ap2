package ma.glsid.designpatterns.decorator.beverage;

public final class Sumatra extends Beverage {
    public Sumatra() {
        description = "Sumatra";
    }

    @Override
    public double cost() {
        return 6.00;
    }
}
