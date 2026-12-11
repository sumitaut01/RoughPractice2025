package guicelearning;

//STEP 1: Create a normal class
//Imagine a simple class:
/**
 * Guice "STEP 1": a plain service with a {@code sayHello()} method. Nothing here
 * knows about Guice - it is just a normal class that other classes want as a
 * dependency. No main method; it is wired up and run from {@link Main}.
 */
public class HelloService {
    public void sayHello() {
        System.out.println("Hello from Guice!");
    }
}
