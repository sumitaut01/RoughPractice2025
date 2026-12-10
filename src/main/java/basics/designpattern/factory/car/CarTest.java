package basics.designpattern.factory.car;

/**
 * Factory demo: ask the factory for a car type and call only the Car interface.
 */
public class CarTest {

    public static void main(String[] args) {

        CarFactory carFactory=new CarFactory();
        carFactory.getCar("suv").assemble();//From SUV

        carFactory.getCar("truck").assemble();//  From Truck
    }
}
