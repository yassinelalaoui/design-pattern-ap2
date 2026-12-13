package ma.glsid.designpatterns.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Composite : un groupe contient des feuilles et/ou d'autres groupes. */
public final class MenuGroup implements Component {
    private final String name;
    private final List<Component> children = new ArrayList<>();

    public MenuGroup(String name) {
        this.name = Objects.requireNonNull(name, "name ne peut pas être null");
    }

    public MenuGroup add(Component child) {
        children.add(Objects.requireNonNull(child, "child ne peut pas être null"));
        return this;
    }

    public boolean remove(Component child) {
        return children.remove(child);
    }

    public List<Component> children() {
        return List.copyOf(children);
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public double totalCost() {
        return children.stream().mapToDouble(Component::totalCost).sum();
    }

    @Override
    public void display(String indentation) {
        System.out.printf("%s+ %s%n", indentation, name);
        for (Component child : children) {
            child.display(indentation + "  ");
        }
    }
}
