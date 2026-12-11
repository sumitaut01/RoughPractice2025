package reporters;

import org.openqa.selenium.WebDriver;

/**
 * Stores the shared {@link WebDriver} in a {@link ThreadLocal} so each parallel
 * test thread gets its own browser session. getDriver/setDriver/unload are the
 * only touchpoints the rest of the framework uses.
 */
public final class DriverManager {

    private DriverManager() {
    }

    // One WebDriver per thread, avoiding conflicts when tests run in parallel.
    private static final ThreadLocal<WebDriver> WEB_DRIVER_THREAD_LOCAL = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return WEB_DRIVER_THREAD_LOCAL.get();
    }

    public static void setDriver(WebDriver driver) {
        WEB_DRIVER_THREAD_LOCAL.set(driver);
    }

    public static void unload() {
        WEB_DRIVER_THREAD_LOCAL.remove();
    }
}