package myproject.tests;


import org.openqa.selenium.WebDriver;

/**
 * Thread-safe holder for the WebDriver.
 *
 * <p>A {@link ThreadLocal} gives every TestNG thread its own driver instance,
 * which is required for parallel test execution. Tests call
 * {@link #getDriver()}; the framework calls {@link #setDriver(WebDriver)} and
 * {@link #remove()}.
 *
 * <p>NOTE: this class is a duplicate of {@code demo.threadlocal.DriverManager}.
 * BaseTest currently uses the {@code demo.threadlocal} version.
 */
public class DriverManager {

    // One WebDriver per thread.
    private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    /** Clears the driver for this thread (call it after quitting the browser). */
    public static void remove() {
        driver.remove();
    }
}
