package ma.glsid.designpatterns.obs;

import ma.glsid.designpatterns.obs.pull.PullDemo;
import ma.glsid.designpatterns.obs.push.PushDemo;

/** Point d'entrée des démonstrations du patron Observer. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        PushDemo.run();
        System.out.println();
        PullDemo.run();
    }
}
