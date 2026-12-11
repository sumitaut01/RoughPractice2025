package basics.RuntimePolyMorphism;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Runtime polymorphism via a factory: {@link DriverManagerNew} is the abstraction; Chrome and
 * Firefox managers are implementations; {@link DriverManagerFactory} picks one at runtime by
 * {@code BrowserType}. The caller ({@link TestSetup}) only depends on the interface, so a new
 * browser needs no change there - classic factory + strategy in a Selenium driver setup.
 */
public interface DriverManagerNew {
    public WebDriver getDriver(); // This method doesn't need BrowserType as an argument anymore
}

/** Supported browser types that the factory can resolve to a driver manager. */
enum BrowserType {
    CHROME,
    FIREFOX
}

/** Returns a concrete ChromeDriver, hidden behind the DriverManagerNew interface. */
class ChromeDriverManager implements DriverManagerNew {
    @Override
    public WebDriver getDriver() {
        // Code to initialize and return ChromeDriver
        // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
        return new ChromeDriver();
    }
}

/** Returns a concrete FirefoxDriver, hidden behind the DriverManagerNew interface. */
class FirefoxDriverManager implements DriverManagerNew {
    @Override
    public WebDriver getDriver() {
        // Code to initialize and return FirefoxDriver
        // System.setProperty("webdriver.gecko.driver", "/path/to/geckodriver");
        return new FirefoxDriver();
    }
}

/** Factory that maps a BrowserType to the matching driver manager implementation. */
class DriverManagerFactory {
    public static DriverManagerNew getManager(BrowserType browserType) {
        switch (browserType) {
            case CHROME:
                return new ChromeDriverManager();
            case FIREFOX:
                return new FirefoxDriverManager();
            default:
                throw new UnsupportedOperationException("Unsupported browser type: " + browserType);
        }
    }
}

/** Client that depends only on the interface + factory, never on a concrete driver. */
class TestSetup {
    public void setup(String browser) {
        // Get browser type from a configuration or test parameter
        BrowserType browserType = BrowserType.valueOf(browser.toUpperCase());

        // Get the correct driver manager from the factory
        DriverManagerNew manager = DriverManagerFactory.getManager(browserType);

        // Get the driver and use it in your tests
        WebDriver driver = manager.getDriver();
        driver.get("https://google.com");
    }
}
