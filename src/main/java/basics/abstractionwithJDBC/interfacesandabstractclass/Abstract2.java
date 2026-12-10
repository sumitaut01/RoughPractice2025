package basics.abstractionwithJDBC.interfacesandabstractclass;

/**
 * Mid-level abstract class in the chain {@link AbstractDemo} -&gt; Abstract2 -&gt;
 * {@link Abstract3}. Provides a concrete {@code subtract()} and adds another abstract
 * method {@code myDisplay()}, so concrete subclasses must implement both
 * {@code display()} (inherited) and {@code myDisplay()}.
 */
public abstract class Abstract2 extends  AbstractDemo{

    public void subtract(){
        System.out.println("this is from Abstract2 subtract");
    }

    abstract void myDisplay();
}
