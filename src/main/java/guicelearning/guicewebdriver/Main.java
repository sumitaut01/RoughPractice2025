package guicelearning.guicewebdriver;

import com.google.inject.Injector;
import com.google.inject.Guice;
//STEP 4: Use Injector in Main
/**
 * Wire-up entry point: builds the Guice injector from {@link AppModule}, asks it for a
 * {@link MyApplication}, and opens a site.
 *
 * <p>Run {@code main(...)} to see Guice inject a WebDriver end-to-end.
 */
public class Main {
    public static void main(String[] args) {

        // Create the injector from our module (which registers WebDriverProvider).
        Injector injector = Guice.createInjector(new AppModule());
        // Guice resolves MyApplication's @Inject WebDriver and wires it up automatically.
        MyApplication app = injector.getInstance(MyApplication.class);
        app.openSite();
    }
}
