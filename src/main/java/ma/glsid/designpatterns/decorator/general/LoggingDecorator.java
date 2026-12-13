package ma.glsid.designpatterns.decorator.general;

/** Ajoute un comportement avant et après celui du composant décoré. */
public final class LoggingDecorator extends Decorator {
    public LoggingDecorator(Component component) {
        super(component);
    }

    @Override
    public void perform() {
        System.out.println("Avant : début du traitement décoré.");
        component.perform();
        System.out.println("Après : fin du traitement décoré.");
    }
}
