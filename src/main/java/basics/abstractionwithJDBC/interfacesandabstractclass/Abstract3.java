package basics.abstractionwithJDBC.interfacesandabstractclass;

/**
 * Concrete leaf of the hierarchy: implements the abstract {@code myDisplay()} from
 * {@link Abstract2} and {@code display()} from {@link AbstractDemo}, so it can be
 * instantiated.
 */
public class Abstract3  extends  Abstract2{
    @Override
    void myDisplay() {
        System.out.println("implemeted myDisplay ");
    }

    @Override
    public void display() {
        System.out.println("implemeted display ");
    }
}
