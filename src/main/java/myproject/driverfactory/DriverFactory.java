package myproject.driverfactory;

import myproject.enums.BrowserType;
import myproject.enums.RemoteProvider;
import myproject.enums.RunMode;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import myproject.utils.ConfigReader;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Creates and destroys the {@link WebDriver} used by the tests.
 *
 * <p>All decisions are driven by {@code src/test/resources/config.properties}:
 * <ul>
 *   <li>{@code runmode=LOCAL}  - start a browser on this machine</li>
 *   <li>{@code runmode=REMOTE} - connect to Selenium Grid / a cloud provider and
 *       use the matching {@code gridUrl*} property</li>
 * </ul>
 * The {@code browser} property selects Chrome or Firefox.
 *
 * <p>Typical flow: {@link myproject.utils.ConfigReader} reads the config,
 * {@link #initDriver()} is called from {@code BaseTest} before each test,
 * and {@link #quitDriver()} closes the browser afterwards.
 */
public class DriverFactory {
    // Driver for the current test. NOTE: this is a plain static field, so it is
    // NOT safe for parallel execution. For parallel tests use a ThreadLocal
    // (see demo.threadlocal.DriverManager).
    private static WebDriver driver;

    /**
     * Reads the run mode and browser from config, creates the matching driver
     * and returns it. Called from {@code BaseTest} before every test method.
     *
     * @throws IOException if the temporary Chrome profile directory cannot be created
     */
    public static WebDriver initDriver() throws IOException {
        // valueOf() needs the exact enum name, so "chrome" is normalised to "CHROME".
        RunMode runMode = RunMode.valueOf(ConfigReader.get("runmode").toUpperCase());
        BrowserType browser = BrowserType.valueOf(ConfigReader.get("browser").toUpperCase());

        // LOCAL = browser on this machine; REMOTE = Selenium Grid / cloud provider.
        if (runMode == RunMode.LOCAL) {
            driver = getLocalDriver(browser);
        } else if (runMode == RunMode.REMOTE) {
            // remote mode also needs to know which grid (AWS, AZURE, GITHUB, ...).
            RemoteProvider provider = RemoteProvider.valueOf(ConfigReader.get("remoteprovider").toUpperCase());
            driver = getRemoteDriver(browser, provider);
        }
        return driver;
    }

    /**
     * Starts a browser installed on this machine.
     * Selenium 4's built-in Selenium Manager downloads the matching driver
     * automatically, so no chromedriver.exe path has to be set.
     */
    private static WebDriver getLocalDriver(BrowserType browser) throws IOException {
        switch (browser) {
            case CHROME:
                // These flags let the same code run locally, in Docker and in CI.
                ChromeOptions options = new ChromeOptions();
              //  options.addArguments("--headless=new"); // modern headless mode
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--disable-gpu");
                options.addArguments("--remote-debugging-port=9222");

                // A fresh temporary profile per run avoids "profile already in use"
                // errors and stops tests from sharing cookies/cache.
                Path tempUserData = Files.createTempDirectory("chrome-user-data-");
                options.addArguments("--user-data-dir=" + tempUserData.toAbsolutePath().toString());
                return new ChromeDriver(options);
            case FIREFOX:
                return new FirefoxDriver(new FirefoxOptions());
            default:
                // EDGE is declared in BrowserType but is not implemented yet.
                throw new IllegalArgumentException("Invalid local browser: " + browser);
        }
    }

    /**
     * Connects to a remote Selenium Grid. The grid URL comes from the
     * {@code gridUrl*} property that matches the configured provider.
     */
    private static WebDriver getRemoteDriver(BrowserType browser, RemoteProvider provider) throws IOException {
        // Choose the grid endpoint (e.g. gridUrlaws, gridUrlazure, gridUrlgithub).
        String gridUrl;
        switch (provider) {
            case AWS:
                gridUrl = ConfigReader.get("gridUrlaws");
                break;
            case AZURE:
                gridUrl = ConfigReader.get("gridUrlazure");
                break;
            case GITHUB:
                gridUrl = ConfigReader.get("gridUrlgithub");
                break;
            // NOTE: RemoteProvider.DOCKER exists but is not handled here yet.
            default:
                throw new IllegalArgumentException("Unknown provider: " + provider);
        }

        switch (browser) {
            case CHROME:

                ChromeOptions options=new ChromeOptions();
                // Use a unique user data dir so parallel remote sessions don't clash.
                Path userDataDir = Files.createTempDirectory("chrome-profile-");
                options.addArguments("--user-data-dir=" + userDataDir.toAbsolutePath().toString());

                return new RemoteWebDriver(new URL(gridUrl), options);
            case FIREFOX:
                return new RemoteWebDriver(new URL(gridUrl), new FirefoxOptions());
            default:
                throw new IllegalArgumentException("Invalid remote browser: " + browser);
        }
    }

    /**
     * Ends the WebDriver session and closes every browser window it opened.
     * Safe to call even if {@link #initDriver()} was never called.
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
