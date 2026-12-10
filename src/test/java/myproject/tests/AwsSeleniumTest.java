package myproject.tests;

import demo.threadlocal.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

/**
 * Standalone demo of connecting to a Selenium Grid running on AWS.
 *
 * <p>Run it directly with {@code main()} - it is not a TestNG test and does not
 * use the BaseTest lifecycle.
 */
public class AwsSeleniumTest {
    public static void main(String[] args) throws Exception {
        ChromeOptions options = new ChromeOptions();
        // Point this at the Grid hub. "/wd/hub" is the endpoint Selenium clients
        // use; "/ui" is the human-facing dashboard.
        WebDriver driver = new RemoteWebDriver(
            new URL("http://3.229.28.53:4444/wd/hub"),
            options
        );


        // NOTE: the driver above was never passed to DriverManager.setDriver(),
        // so DriverManager.getDriver() returns null and the next line fails.
        // The working equivalent would be: driver.get("https://www.google.com");
        DriverManager.getDriver().get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
        DriverManager.getDriver().quit();
    }
}


///ui → for humans (dashboard).
//
//        /wd/hub → for Selenium clients (your test code).
//
//        / → base endpoint.