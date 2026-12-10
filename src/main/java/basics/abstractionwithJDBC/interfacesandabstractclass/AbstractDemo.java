package basics.abstractionwithJDBC.interfacesandabstractclass;

/**
 * Root abstract class: holds common fields (age, name), a concrete {@code sum()}, and an
 * abstract {@code display()} that every concrete subclass must provide.
 */
public abstract class AbstractDemo {
    int age;
    String name;

    public void sum(){
        System.out.println("printing sum");

    }
    public abstract void display() ;

}
