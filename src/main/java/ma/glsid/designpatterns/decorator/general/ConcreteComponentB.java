package ma.glsid.designpatterns.decorator.general;

public final class ConcreteComponentB extends Component {
    @Override
    public void perform() {
        System.out.println("Second composant concret : traitement alternatif exécuté.");
    }
}
