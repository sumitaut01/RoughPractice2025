package selenium.waits;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

/**
 * FluentWait example: wait until the page title becomes "something".
 *
 * <p>{@link FluentWait} is the most configurable wait. You control the total
 * timeout, how often Selenium re-checks, and which exceptions to ignore.
 * {@code WebDriverWait} is simply a FluentWait with common defaults.
 */
public class R2_MyFluentWait {

    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();

        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))      // total wait time
                .pollingEvery(Duration.ofSeconds(1))      // check every 1 sec
                .ignoring(Exception.class);               // ignore exceptions


        //Calling
        // until() runs the lambda repeatedly until it returns true or the timeout expires.
        wait.until(d -> d.getTitle().equals("something"));




    }
}
