package demo;

import demo.threadlocal.DriverManager;
import myproject.enums.BrowserType;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * ThreadLocal driver pattern with TestNG lifecycle: create a driver in
 * {@code @BeforeMethod}, store it in {@link DriverManager}, use it in the test, then
 * quit and clear it in {@code @AfterMethod}. This keeps parallel methods isolated.
 */
public class TestExample {

    @BeforeMethod
    public void setup() {
        WebDriver driver = DriverFactory.getDriver(BrowserType.CHROME);
        // Store the driver in the ThreadLocal so this thread's tests use it (parallel-safe).
        DriverManager.setDriver(driver);
    }

    @Test
    public void method1() {
        DriverManager.getDriver().get("https://www.google.com");
        System.out.println("Title: " + DriverManager.getDriver().getTitle());
    }

    @Test
    public void method2() {
        DriverManager.getDriver().get("https://www.facebook.com");
        System.out.println("Title: " + DriverManager.getDriver().getTitle());
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.getDriver().quit();
        // Always clear the ThreadLocal entry, otherwise the thread leaks the driver.
        DriverManager.remove();
    }
}
