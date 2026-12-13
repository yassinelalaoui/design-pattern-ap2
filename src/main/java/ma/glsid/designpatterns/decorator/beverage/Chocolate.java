package ma.glsid.designpatterns.decorator.beverage;

public final class Chocolate extends CondimentDecorator {
    public Chocolate(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " au chocolat";
    }

    @Override
    public double cost() {
        return beverage.cost() + 1.20;
    }
}
