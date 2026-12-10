package myproject.tests;


import com.aventstack.extentreports.ExtentReports;
import demo.threadlocal.DriverManager;
import myproject.Reporters.ExtentReportNew;
import myproject.driverfactory.DriverFactory;
import org.apache.http.io.SessionOutputBuffer;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import reporters.ExtentLogger;

import java.lang.reflect.Method;

/**
 * Base class for the TestNG tests in {@code myproject.tests}.
 *
 * <p>Lifecycle:
 * <ul>
 *   <li>@BeforeSuite  - start ExtentReports (once)</li>
 *   <li>@BeforeMethod - create a browser, store it in the ThreadLocal DriverManager,
 *       and create a new ExtentReports test entry</li>
 *   <li>@AfterMethod  - close the browser and clear the ThreadLocal</li>
 *   <li>@AfterSuite   - write Report.html (once)</li>
 * </ul>
 *
 * <p>NOTE: the DriverManager below is {@code demo.threadlocal.DriverManager},
 * not {@code myproject.tests.DriverManager}; the two classes have the same API
 * but keep separate ThreadLocal storage.
 */
public class BaseTest {
    // Also kept as a field so tests can use "driver" directly (see Test1).
    WebDriver driver;

    @BeforeSuite
    public void setupExtent(){
        // Create the report + HTML file before the first test runs.
        ExtentReportNew.init();
    }

    @AfterSuite
    public void flushExtent(){
        // Write all collected results to Report.html.
        ExtentReportNew.flush();
    }

    /** Runs before every @Test method. */
    @BeforeMethod
    public void setUp(Method m) throws Exception {
        // 1) Create the browser using config.properties (local or remote).
        driver = DriverFactory.initDriver();
        // 2) Make it available to the test through the ThreadLocal holder.
        DriverManager.setDriver(driver);
        // 3) Create a report entry named after the test method.
        ExtentReportNew.createTest(m.getName());


        System.out.println("-------------------------------");

        // NOTE: reads the OS environment variable "runmode", not the Maven
        // property. It is often null even when tests run fine.
        String env = System.getenv("runmode");
        System.out.println("Running in environment: " + env);
        System.out.println("-------------------------------");
    }


    /** Runs after every @Test method, pass or fail. */
    @AfterMethod
    public void tearDown() {
        // Close the browser, then remove the ThreadLocal entry so the next
        // test does not accidentally reuse a dead driver.
        DriverManager.getDriver().quit();
        DriverManager.remove();
    }
}
