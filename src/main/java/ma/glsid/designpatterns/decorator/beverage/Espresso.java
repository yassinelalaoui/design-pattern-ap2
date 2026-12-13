package ma.glsid.designpatterns.decorator.beverage;

public final class Espresso extends Beverage {
    public Espresso() {
        description = "Expresso";
    }

    @Override
    public double cost() {
        // La transcription n'indique pas clairement le tarif de l'expresso.
        return 5.00;
    }
}
