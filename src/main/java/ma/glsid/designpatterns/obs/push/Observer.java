package ma.glsid.designpatterns.obs.push;

/** Un observateur reçoit directement la nouvelle valeur (variante Push). */
@FunctionalInterface
public interface Observer {
    void update(int newState);
}
