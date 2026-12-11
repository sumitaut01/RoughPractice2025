package guicelearning;

import com.google.inject.AbstractModule;

//STEP 3: Create a Module (brain of Guice)
/**
 * Guice "STEP 3": the module ("brain" of Guice) that declares the bindings.
 * {@code configure()} tells Guice how to create {@link HelloService} (a single
 * shared instance). No main method; it is passed to the injector in {@link Main}.
 */
public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        // If someone needs HelloService, create a new HelloService object
        bind(HelloService.class).toInstance(new HelloService());
    }
}

//This tells Guice HOW to create HelloService.