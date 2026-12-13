package ma.glsid.designpatterns.obs.pull;

/** L'observateur récupère l'état auprès du sujet au lieu de le recevoir. */
public final class PullStateObserver implements Observer {
    @Override
    public void update(Observable observable) {
        // Le cours montre le cast et son contrôle avec instanceof (Java 17).
        if (observable instanceof ObservableImpl source) {
            System.out.printf("Pull — nouvel état récupéré : %d%n", source.getState());
        }
    }
}
