package ma.glsid.designpatterns.decorator.beverage;

/** Exemple Starbucks : des suppléments décorent une boisson sans la modifier. */
public final class BeverageDecoratorDemo {
    private BeverageDecoratorDemo() {
    }

    public static void run() {
        System.out.println("=== Exemple des boissons et suppléments ===");

        Beverage beverage = new Sumatra();
        print(beverage);

        // Chaque décorateur devient la boisson courante et enveloppe la précédente.
        beverage = new Chocolate(beverage);
        print(beverage);
        beverage = new Caramel(beverage);
        print(beverage);

        Beverage decaf = new Decaf();
        print(new WhippedCream(new Hazelnut(decaf)));

        // Les suppléments peuvent se répéter, sans créer une classe par combinaison.
        Beverage repeatedCondiments = new Chocolate(
                new Caramel(
                        new Chocolate(
                                new Caramel(
                                        new Hazelnut(new Sumatra())))));
        print(repeatedCondiments);
    }

    private static void print(Beverage beverage) {
        System.out.printf("%s — %.2f%n", beverage.getDescription(), beverage.cost());
    }
}
