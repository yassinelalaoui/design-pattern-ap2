package ma.glsid.designpatterns.obs.push;

/** Premier observateur : affiche chaque nouvelle valeur reçue. */
public final class DisplayObserver implements Observer {
    @Override
    public void update(int newState) {
        System.out.printf("Affichage — nouvel état : %d%n", newState);
    }
}
