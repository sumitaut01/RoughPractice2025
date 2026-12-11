package demo.threadlocal;

import org.openqa.selenium.WebDriver;

/**
 * Thread-safe holder for the WebDriver used by the myproject framework.
 *
 * <p>BaseTest calls {@link #setDriver(WebDriver)} before each test and
 * {@link #remove()} after it. Because the storage is a {@link ThreadLocal},
 * parallel tests cannot see or close each other's browser.
 */
public class DriverManager {

    // One WebDriver per TestNG thread.
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    /** Clears this thread's entry - call after quitting the browser. */
    public static void remove() {
        driver.remove();
    }
}
