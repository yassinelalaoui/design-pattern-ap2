package ma.glsid.designpatterns.decorator.beverage;

/** Composant de base : une boisson possède une description et un coût. */
public abstract class Beverage {
    protected String description;

    public String getDescription() {
        return description;
    }

    public abstract double cost();
}
