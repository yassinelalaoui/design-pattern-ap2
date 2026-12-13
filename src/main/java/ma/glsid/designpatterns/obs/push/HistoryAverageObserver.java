package ma.glsid.designpatterns.obs.push;

import java.util.ArrayList;
import java.util.List;

/** Deuxième observateur : conserve les états reçus et calcule leur moyenne. */
public final class HistoryAverageObserver implements Observer {
    private final List<Integer> history = new ArrayList<>();

    @Override
    public void update(int newState) {
        history.add(newState);
        double average = history.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.printf("Historique %s — moyenne : %.2f%n", history, average);
    }

    public List<Integer> getHistory() {
        return List.copyOf(history);
    }
}
