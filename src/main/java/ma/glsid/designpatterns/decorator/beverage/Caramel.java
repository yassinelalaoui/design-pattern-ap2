package ma.glsid.designpatterns.decorator.beverage;

public final class Caramel extends CondimentDecorator {
    public Caramel(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " au caramel";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.80;
    }
}
