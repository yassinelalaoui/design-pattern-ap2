package ma.glsid.designpatterns.decorator.general;

public final class ConcreteComponentA extends Component {
    @Override
    public void perform() {
        System.out.println("Composant concret : traitement initial exécuté.");
    }
}
