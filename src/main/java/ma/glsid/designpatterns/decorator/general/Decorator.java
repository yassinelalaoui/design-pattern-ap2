package ma.glsid.designpatterns.decorator.general;

import java.util.Objects;

/** Le décorateur est un composant et contient le composant qu'il enveloppe. */
public abstract class Decorator extends Component {
    protected final Component component;

    protected Decorator(Component component) {
        this.component = Objects.requireNonNull(component, "component ne peut pas être null");
    }
}
