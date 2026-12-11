package guicelearning.guicewebdriver;

import com.google.inject.Inject;
import org.openqa.selenium.WebDriver;

//STEP 3: Inject WebDriver in your class
/**
 * Consumer that receives a {@link WebDriver} through constructor injection.
 *
 * <p>{@code @Inject} tells Guice to supply the WebDriver (from {@link AppModule}) when
 * building this class; {@link Main} then calls {@link #openSite()}.
 */
public class MyApplication {

    private final WebDriver driver;

    @Inject
    public MyApplication(WebDriver driver) {
        this.driver = driver;
    }

    public void openSite() {
        driver.get("https://google.com");
    }
}
