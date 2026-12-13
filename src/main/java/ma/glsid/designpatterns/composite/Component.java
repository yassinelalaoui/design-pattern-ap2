package ma.glsid.designpatterns.composite;

/** Opérations communes aux éléments simples et aux groupes de l'arbre. */
public interface Component {
    String name();

    double totalCost();

    void display(String indentation);
}
