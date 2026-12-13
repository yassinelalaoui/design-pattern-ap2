package ma.glsid.designpatterns.obs.push;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Implémentation concrète du sujet de la démonstration Push. */
public final class ObservableImpl implements Observable {
    private final List<Observer> observers = new ArrayList<>();
    private int state;

    @Override
    public void subscribe(Observer observer) {
        Objects.requireNonNull(observer, "observer ne peut pas être null");
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        // Une copie permet à un observateur de se désabonner pendant une notification.
        for (Observer observer : List.copyOf(observers)) {
            observer.update(state);
        }
    }

    public int getState() {
        return state;
    }

    /** La modification de l'état déclenche automatiquement la notification. */
    public void setState(int state) {
        this.state = state;
        notifyObservers();
    }
}
