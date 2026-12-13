package ma.glsid.designpatterns.decorator.general;

/** Montre le chaînage récursif de composants et de décorateurs. */
public final class GeneralDecoratorDemo {
    private GeneralDecoratorDemo() {
    }

    public static void run() {
        System.out.println("=== Structure générale du décorateur ===");
        Component component = new ConcreteComponentA();
        component = new LoggingDecorator(component);
        component = new NotificationDecorator(component);
        component.perform();
    }
}
