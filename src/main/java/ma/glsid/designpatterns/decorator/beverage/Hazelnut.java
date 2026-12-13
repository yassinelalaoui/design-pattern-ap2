package ma.glsid.designpatterns.decorator.beverage;

public final class Hazelnut extends CondimentDecorator {
    public Hazelnut(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " à la noisette";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.50;
    }
}
