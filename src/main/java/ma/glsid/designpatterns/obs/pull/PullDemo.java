package ma.glsid.designpatterns.obs.pull;

/** Démonstration de l'envoi du sujet et de la lecture à la demande. */
public final class PullDemo {
    private PullDemo() {
    }

    public static void run() {
        System.out.println("=== Variante Pull ===");
        ObservableImpl observable = new ObservableImpl();
        Observer observer = new PullStateObserver();
        observable.subscribe(observer);

        observable.setState(60);
        observable.setState(80);
        observable.unsubscribe(observer);
        observable.setState(100);
    }
}
