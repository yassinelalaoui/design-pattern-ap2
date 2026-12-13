package ma.glsid.designpatterns.obs.pull;

/** L'observateur reçoit le sujet puis choisit quand lire son état (variante Pull). */
@FunctionalInterface
public interface Observer {
    void update(Observable observable);
}
