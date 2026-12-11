package guicelearning;

import com.google.inject.Guice;
import com.google.inject.Injector;

//STEP 4: Create Injector manually (No TestNG)
/**
 * Guice "STEP 4": the entry point that wires everything together by hand (no
 * TestNG/Spring). It builds an {@code Injector} from {@link AppModule}, asks it
 * for a {@link MyApplication}, and runs it. Run via your IDE or
 * {@code java guicelearning.Main}.
 */
public class Main {
    public static void main(String[] args) {

        Injector injector = Guice.createInjector(new AppModule());
        // Guice builds MyApplication and injects HelloService into its constructor.
        MyApplication app = injector.getInstance(MyApplication.class);
        app.run();
    }
}


//What Guice does here:
//
//Looks at AppModule
//Sees that you bound HelloService
//
//Creates HelloService
//Creates MyApplication
//
//Injects HelloService into MyApplication constructor
//
//Runs app.run()
