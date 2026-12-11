package demo;

import demo.threadlocal.DriverManager;
import myproject.enums.BrowserType;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

/**
 * Same ThreadLocal driver idea as {@link TestExample}, but setup and teardown are
 * repeated inside each test instead of using @BeforeMethod/@AfterMethod.
 *
 * <p>Works, but duplicates code and risks leaking a driver if a test fails before
 * quit(); the lifecycle approach in TestExample is cleaner.
 */
public class TestExample2 {

    @Test
    public void method1() {
        WebDriver driver = DriverFactory.getDriver(BrowserType.CHROME);
        DriverManager.setDriver(driver);
        DriverManager.getDriver().get("https://www.rediff.com");
        System.out.println("Title: " + driver.getTitle());
        // Manual teardown inside the test: works, but repeats setup/cleanup in every method.
        DriverManager.getDriver().quit();
        DriverManager.remove();
    }

    @Test
    public void method2() {
        WebDriver driver = DriverFactory.getDriver(BrowserType.CHROME);
        DriverManager.setDriver(driver);
        DriverManager.getDriver().get("https://www.yahoo.com");
        System.out.println("Title: " + driver.getTitle());
        DriverManager.getDriver().quit();
        DriverManager.remove();
    }
}
