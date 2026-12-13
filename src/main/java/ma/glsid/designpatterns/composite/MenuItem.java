package ma.glsid.designpatterns.composite;

import java.util.Objects;

/** Feuille de l'arbre : un élément simple ne contient pas de sous-élément. */
public final class MenuItem implements Component {
    private final String name;
    private final String description;
    private final double price;

    public MenuItem(String name, String description, double price) {
        this.name = Objects.requireNonNull(name, "name ne peut pas être null");
        this.description = Objects.requireNonNull(description, "description ne peut pas être null");
        if (price < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif");
        }
        this.price = price;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public double totalCost() {
        return price;
    }

    @Override
    public void display(String indentation) {
        System.out.printf("%s- %s : %s (%.2f)%n", indentation, name, description, price);
    }
}
