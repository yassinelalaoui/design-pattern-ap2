package ma.glsid.designpatterns.composite;

/** Complément pédagogique autonome : un menu imbriqué construit comme un arbre. */
public final class CompositeDemo {
    private CompositeDemo() {
    }

    public static void run() {
        System.out.println("=== Complément Composite : menu hiérarchique ===");

        MenuGroup breakfast = new MenuGroup("Petit-déjeuner")
                .add(new MenuItem("Café", "Sumatra", 6.00))
                .add(new MenuItem("Viennoiserie", "Croissant", 4.00));

        MenuGroup lunch = new MenuGroup("Déjeuner")
                .add(new MenuItem("Plat", "Tajine de légumes", 32.00))
                .add(new MenuItem("Boisson", "Eau minérale", 5.00));

        MenuGroup desserts = new MenuGroup("Desserts")
                .add(new MenuItem("Fruit", "Salade de fruits", 12.00))
                .add(new MenuItem("Pâtisserie", "Gâteau au chocolat", 16.00));
        lunch.add(desserts);

        MenuGroup completeMenu = new MenuGroup("Carte")
                .add(breakfast)
                .add(lunch);

        // Une même interface permet d'afficher ou de calculer sur toute la hiérarchie.
        completeMenu.display("");
        System.out.printf("Total de la carte : %.2f%n", completeMenu.totalCost());

        Component oneItem = breakfast.children().get(0);
        System.out.printf("Même opération sur une feuille (%s) : %.2f%n",
                oneItem.name(), oneItem.totalCost());
    }
}
