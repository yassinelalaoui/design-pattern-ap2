package ma.glsid.designpatterns.obs.push;

/** Démonstration de subscribe, notify, unsubscribe, classe anonyme et lambda. */
public final class PushDemo {
    private PushDemo() {
    }

    public static void run() {
        System.out.println("=== Variante Push ===");
        ObservableImpl observable = new ObservableImpl();
        Observer display = new DisplayObserver();
        Observer history = new HistoryAverageObserver();

        // Deux observateurs concrets, comme dans la démonstration du cours.
        observable.subscribe(display);
        observable.subscribe(history);

        // L'interface ne possède qu'une méthode : elle accepte une classe anonyme...
        Observer anonymousObserver = new Observer() {
            @Override
            public void update(int newState) {
                System.out.printf("Observateur anonyme — état reçu : %d%n", newState);
            }
        };
        observable.subscribe(anonymousObserver);

        // ...ou une expression lambda depuis Java 8.
        Observer lambdaObserver = state -> System.out.printf("Lambda — état reçu : %d%n", state);
        observable.subscribe(lambdaObserver);

        observable.setState(60);
        observable.setState(80);
        observable.setState(100);

        System.out.println("Désabonnement de l'observateur d'historique.");
        observable.unsubscribe(history);
        observable.setState(70);
    }
}
