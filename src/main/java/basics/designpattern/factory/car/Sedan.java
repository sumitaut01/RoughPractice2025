package basics.designpattern.factory.car;

/** Concrete Car implementation returned for type "Sedan". */
public class Sedan implements Car {
    @Override
    public void assemble() {
        System.out.println("From Sedan");
    }
}
