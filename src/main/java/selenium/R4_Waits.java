package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Explicit-wait examples.
 *
 * <p>WebDriverWait is a FluentWait specialised for WebDriver. Both demos wait
 * for a title that never appears, so they end in TimeoutException - that is the
 * expected output recorded in the comments below.
 */
public class R4_Waits {

    //public class WebDriverWait
//extends org.openqa.selenium.support.ui.FluentWait<org.openqa.selenium.WebDriver>
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Intentional timeout: the real title is "Selenium", not this text.
        wait.until(ExpectedConditions.titleIs("somr random text"));
        driver.quit();
    }

    @Test
    public void Test() {
        WebDriver driver = new ChromeDriver();
        // FluentWait configured by hand: poll every second, ignore all errors.
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .ignoring(Exception.class)
                .pollingEvery(Duration.ofSeconds(1))
                .withTimeout(Duration.ofSeconds(10))
                .withMessage("--failed to find something");

        driver.get("http://www.google.com");
        // Same intentional timeout as above.
        wait.until(ExpectedConditions.titleIs("some title"));
        driver.quit();
    }

//Exception in thread "main" org.openqa.selenium.TimeoutException: Expected condition failed: waiting for title to be "somr random text". Current title: "Selenium" (tried for 10 second(s) with 500 milliseconds interval)
//Build info: version: '4.34.0', revision: '707dcb4246*'
//System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.3'
//Driver info: org.openqa.selenium.chrome.ChromeDriver
//Capabilities {acceptInsecureCerts: false, browserName: chrome, browserVersion: 137.0.7151.69, chrome: {chromedriverVersion: 137.0.7151.119 (e0ac9d12dff..., userDataDir: C:\Users\inraus02\AppData\L...}, fedcm:accounts: true, goog:chromeOptions: {debuggerAddress: localhost:49776}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:49776/devtoo..., se:cdpVersion: 137.0.7151.69, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
//Session ID: 7c60d762447c397258ec6ce5ce4dcfb9
//    at org.openqa.selenium.support.ui.WebDriverWait.timeoutException(WebDriverWait.java:84)
//    at org.openqa.selenium.support.ui.FluentWait.until(FluentWait.java:228)
//    at selenium.R4_Waits.main(R4_Waits.java:23)
//
//    Process finished with exit code 1

    @Test
    public void Rough() {

        WebDriver driver=new ChromeDriver();
        driver.manage().deleteAllCookies();

        driver.get("http://www.rediff.com");
        // Chained configuration; the cast is redundant but harmless.
        WebDriverWait wait= (WebDriverWait) new WebDriverWait(driver,Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(1))
                .withMessage("In progress..")
                .ignoring(Exception.class);

        wait.until(ExpectedConditions.titleIs("this is it"));
    }

}
