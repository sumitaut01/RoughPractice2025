package myproject.Reporters;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import java.util.Objects;

/**
 * Holds the current ExtentReports test node per thread.
 *
 * <p>Using a {@link ThreadLocal} means each TestNG thread logs to its own test
 * entry, even when tests run in parallel. {@link ExtentLogger} reads the node
 * from here; TestNG listeners/tests set and clear it.
 *
 * <p>Utility class: not meant to be instantiated.
 */
public final class ExtentManager {

    // Private constructor prevents "new ExtentManager()".
    private ExtentManager() {
    }

    // One ExtentTest per thread -> safe for parallel execution.
    private static final ThreadLocal<ExtentTest> EXTENTTEST_THREAD_LOCAL = new ThreadLocal<>();

    public static ExtentTest getExtentTest() {
        return EXTENTTEST_THREAD_LOCAL.get();

    }


    public static void setExtentTest(ExtentTest test) {
        EXTENTTEST_THREAD_LOCAL.set(test);
    }

    /**
     * Marks the current test as finished in the report, then removes it from the
     * ThreadLocal so the next test starts clean. Always call this in @AfterMethod.
     */
    public static void unload() {

        try{
        if (!Objects.isNull(EXTENTTEST_THREAD_LOCAL)) {
            //ExtentManager.getExtentTest().log(Status.INFO, "Test Finished", MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenShotUtils.getScreenShot()).build());
            ExtentManager.getExtentTest().log(Status.INFO, "Test Finished");
            EXTENTTEST_THREAD_LOCAL.remove();
        }
        }
        catch (Exception oEx){
            // Log the cleanup problem instead of failing the test itself.
            ExtentManager.getExtentTest().log(Status.FAIL, "Test Finished with Exception=>"+ oEx.fillInStackTrace().getLocalizedMessage());
            EXTENTTEST_THREAD_LOCAL.remove();
        }

    }
}