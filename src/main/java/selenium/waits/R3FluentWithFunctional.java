package selenium.waits;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.function.Function;

/**
 * Notes-only file: a {@link FluentWait} built with an anonymous {@link Function}.
 *
 * <p>Same behaviour as {@code new FluentWait<>(driver).withTimeout(...)
 * .pollingEvery(...).ignoring(...)}, then {@code until(d -> condition)}. The whole
 * example is commented out; it documents the pre-lambda syntax.
 */
public class R3FluentWithFunctional {

//    WebDriver driver=new ChromeDriver();
//    Wait<WebDriver> wait = new FluentWait<>(driver)
//            .withTimeout(Duration.ofSeconds(30))
//            .pollingEvery(Duration.ofSeconds(1))
//            .ignoring(NoSuchElementException.class);
//
//wait.until(new Function<WebDriver, Boolean>() {
//        public Boolean apply(WebDriver d) {
//            return d.getTitle().equals("something");
//        }
//    });

}
