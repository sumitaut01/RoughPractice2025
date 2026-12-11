package seleniummcp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Lazily-created singleton {@link WebDriver} shared by all the MCP tools.
 *
 * <p>Creates one ChromeDriver on first use and returns the same instance afterwards, so
 * every tool drives the same browser window.
 */
public class DriverManager {

    private static WebDriver driver;

    public static WebDriver getDriver() {

        // Lazy init: build the driver only on the first call, then reuse it.
        if(driver == null) {

            driver = new ChromeDriver();
        }

        return driver;
    }
}