package basics.designpattern.factory.car;

/** Concrete Car implementation returned for type "Truck". */
public class Truck implements Car{
    @Override
    public void assemble() {
        System.out.println("From Truck");
    }
}
