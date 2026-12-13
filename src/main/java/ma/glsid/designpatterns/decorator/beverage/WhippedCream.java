package ma.glsid.designpatterns.decorator.beverage;

public final class WhippedCream extends CondimentDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " avec chantilly";
    }

    @Override
    public double cost() {
        return beverage.cost() + 2.00;
    }
}
