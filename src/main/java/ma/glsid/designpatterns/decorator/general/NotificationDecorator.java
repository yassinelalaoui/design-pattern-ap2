package ma.glsid.designpatterns.decorator.general;

/** Un second décorateur, chaînable autour du premier. */
public final class NotificationDecorator extends Decorator {
    public NotificationDecorator(Component component) {
        super(component);
    }

    @Override
    public void perform() {
        component.perform();
        System.out.println("Responsabilité ajoutée : notification envoyée.");
    }
}
