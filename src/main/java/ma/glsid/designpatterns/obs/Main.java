package ma.glsid.designpatterns.obs;

import ma.glsid.designpatterns.obs.pull.PullDemo;
import ma.glsid.designpatterns.obs.push.PushDemo;
import ma.glsid.designpatterns.decorator.beverage.BeverageDecoratorDemo;
import ma.glsid.designpatterns.decorator.general.GeneralDecoratorDemo;
import ma.glsid.designpatterns.composite.CompositeDemo;

/** Point d'entrée des démonstrations déjà intégrées à l'AP. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        PushDemo.run();
        System.out.println();
        PullDemo.run();
        System.out.println();
        GeneralDecoratorDemo.run();
        System.out.println();
        BeverageDecoratorDemo.run();
        System.out.println();
        CompositeDemo.run();
    }
}
