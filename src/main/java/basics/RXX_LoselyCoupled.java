package basics;
//Coupling refers to how much one class or module depends on another.
//        Tight Coupling: High dependency (bad for flexibility)
//        Loose Coupling: Low dependency (preferred)
/**
 * Loose coupling via an interface: {@code CarNew} depends on the {@code EngineNew}
 * interface, and a concrete {@code PetrolEngine} is injected. The class depends on an
 * abstraction, so a different engine can be substituted without touching {@code CarNew}.
 * Contrast with {@link RXX_TightCoupling}.
 */
public class RXX_LoselyCoupled {

    EngineNew engineNew=new PetrolEngine(); // interface reference to a concrete implementation
    CarNew carNew=new CarNew(engineNew);

}



interface EngineNew{
    public void start();
}

class PetrolEngine implements  EngineNew{
    @Override
    public void start() {
        System.out.println("Inside Petrol Engine");
    }
}

class CarNew{
private  EngineNew engineNew; // field typed to the interface
    CarNew(EngineNew engineNew){
    engineNew.start(); // calling through the interface decouples CarNew from the concrete engine
}
}
