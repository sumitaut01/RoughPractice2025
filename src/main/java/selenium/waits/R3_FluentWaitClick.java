package selenium.waits;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Retry-click example: wrap a click in a WebDriverWait so stale elements and
 * timing problems are retried instead of failing immediately.
 *
 * <p>Two overloads are shown: one locates the element again on every attempt
 * (robust), the other reuses a single WebElement (only works if that element
 * stays valid).
 */
public class R3_FluentWaitClick {

@Test
        public void withByLocator(){
        WebDriver driver=new ChromeDriver();
        String url="https://testautomationpractice.blogspot.com/";
        By lnkHome= By.xpath("(//a[normalize-space()='Home'])[1]");
        driver.get(url);

        WebElement ele=driver.findElement(lnkHome);
        ele.click();
        // Refresh invalidates the old element, so the retry below re-finds it.
        driver.navigate().refresh();
        clickWithRetry(driver, lnkHome, 20);

        driver.quit();

    }

    /**
     * Same idea, but passing the WebElement found BEFORE the refresh.
     * NOTE: that element is stale, and a stale reference never becomes valid
     * again, so this overload keeps retrying until the timeout.
     */
    @Test
    public void withWebElement() {
        WebDriver driver=new ChromeDriver();
        String url="https://testautomationpractice.blogspot.com/";
        By lnkHome= By.xpath("(//a[normalize-space()='Home'])[1]");
        driver.get(url);
        WebElement ele=driver.findElement(lnkHome);
        ele.click();
        driver.navigate().refresh();
        clickWithRetry(driver, ele, 20);
        driver.quit();
    }

    /** Retries until the click succeeds; a fresh lookup happens on each poll. */
    public static void clickWithRetry(WebDriver driver,By locator, int timeoutSeconds) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        wait.withMessage("Waiting for "+locator.toString());
        // ignore() keeps polling if the element briefly goes stale or is missing.
        wait.ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    WebElement element = d.findElement(locator);
                    element.click();
                    return true;
                });
    }

    /** Retries clicking an existing element reference (see caveat above). */
    public static void clickWithRetry(WebDriver driver,WebElement element, int timeoutSeconds) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        wait.withMessage("Waiting for "+element.toString());
        wait.ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    element.click();
                    return true;
                });
    }
}
