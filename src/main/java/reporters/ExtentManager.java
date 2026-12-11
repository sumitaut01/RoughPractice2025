package reporters;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import java.util.Objects;

/**
 * Holds the current test's Extent {@link ExtentTest} in a {@link ThreadLocal} so
 * each parallel thread logs to its own report node. The private constructor
 * makes it a static-only utility class.
 */
public final class ExtentManager {

    private ExtentManager() {
    }

    // ThreadLocal isolates one ExtentTest per thread, so parallel tests never mix
    // up their report entries.
    private static final ThreadLocal<ExtentTest> EXTENTTEST_THREAD_LOCAL = new ThreadLocal<>();

    public static ExtentTest getExtentTest() {
        return EXTENTTEST_THREAD_LOCAL.get();

    }


    public static void setExtentTest(ExtentTest test) {
        EXTENTTEST_THREAD_LOCAL.set(test);
    }

    public static void unload() {

        // Log completion and clear the thread's test so the ThreadLocal does not
        // leak state into the next test on the same thread.
        try{
        if (!Objects.isNull(EXTENTTEST_THREAD_LOCAL)) {
            //ExtentManager.getExtentTest().log(Status.INFO, "Test Finished", MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenShotUtils.getScreenShot()).build());
            ExtentManager.getExtentTest().log(Status.INFO, "Test Finished");
            EXTENTTEST_THREAD_LOCAL.remove();
        }
        }
        catch (Exception oEx){
            ExtentManager.getExtentTest().log(Status.FAIL, "Test Finished with Exception=>"+ oEx.fillInStackTrace().getLocalizedMessage());
            EXTENTTEST_THREAD_LOCAL.remove();
        }

    }
}
