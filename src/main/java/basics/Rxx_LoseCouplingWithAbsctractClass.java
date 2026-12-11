package basics;

/**
 * Loose coupling via an abstract class: {@code CarTwo} depends on the {@code EngineTwo}
 * abstraction, and the concrete {@code ElectricEngine} is injected through the constructor
 * (constructor injection). This lets you swap engine types without changing {@code CarTwo}.
 * Run main to see the engine start/stop.
 */
public class Rxx_LoseCouplingWithAbsctractClass {
    public static void main(String[] args) {

        EngineTwo engineTwo = new ElectricEngine(); // concrete engine, but referenced as the abstract type
        CarTwo two = new CarTwo(engineTwo);
        two.startCar();
        two.stopCar();
//starte electricengine
//Stopping Engine

    }
}


abstract class EngineTwo {
    public abstract void start();

    public void stop() {
        System.out.println("Stopping Engine");
    }
}

class ElectricEngine extends EngineTwo {
    @Override
    public void start() {
        System.out.println("starte electricengine");
    }
}


class CarTwo {
    EngineTwo engineNew; // dependency is the abstraction, not a concrete class

    //constructor injection - the dependency is passed in from outside
    CarTwo(EngineTwo engineNew) {
        this.engineNew = engineNew;
    }

    void startCar() {
        engineNew.start();
    }

    void stopCar() {
        engineNew.stop();
    }

}

