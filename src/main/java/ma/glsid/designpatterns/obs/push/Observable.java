package ma.glsid.designpatterns.obs.push;

/** Sujet observable auquel plusieurs observateurs peuvent s'abonner. */
public interface Observable {
    void subscribe(Observer observer);

    void unsubscribe(Observer observer);

    void notifyObservers();
}
