package basics.designpattern.factory.car;

/** Concrete Car implementation returned for type "SUV". */
public class Suv implements Car{
    @Override
    public void assemble() {
        System.out.println("From SUV");
    }
}
