package basics;

/**
 * Tight coupling: {@code Car} directly creates and holds a concrete {@code Engine}, so it
 * cannot easily swap in a different engine type. This is the anti-pattern that loose
 * coupling (via an interface) avoids - contrast with {@link RXX_LoselyCoupled}.
 */
public class RXX_TightCoupling {
}

class Engine {
    void start() {
        System.out.println("Engine starting");
    }
}

class Car {
    Engine engine = new Engine(); // tight coupling - Car is hard-wired to Engine

    void startCar() {
        engine.start();
    }
  //  Here:
//    Car creates and controls Engine → tightly coupled.
//    You cannot easily replace Engine with another type (like ElectricEngine).
}