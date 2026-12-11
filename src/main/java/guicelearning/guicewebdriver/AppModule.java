package guicelearning.guicewebdriver;

import com.google.inject.AbstractModule;
import org.openqa.selenium.WebDriver;

//STEP 2: Bind Provider in Module
/**
 * Guice configuration that binds {@link WebDriver} to {@link WebDriverProvider}.
 *
 * <p>Whenever a class injects WebDriver, Guice calls {@link WebDriverProvider#get()} to
 * produce a new instance.
 */
public class AppModule extends AbstractModule {
    @Override
    protected void configure() {

        bind(WebDriver.class)
            .toProvider(WebDriverProvider.class);  // <-- IMPORTANT
    }
}

//Now Guice knows:
//
//“Whenever someone injects WebDriver, call WebDriverProvider.get()”