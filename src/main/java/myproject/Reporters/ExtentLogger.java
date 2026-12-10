package myproject.Reporters;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

/**
 * Convenience wrappers around ExtentReports logging.
 * Each method writes one line to the test node stored in {@link ExtentManager}
 * for the current thread.
 *
 * <p>Example: {@code ExtentLogger.logInfo("Opened Google")};
 */
public class ExtentLogger {

    /** Adds an informational line to the current test in the report. */
    public static void logInfo(String details){
        ExtentManager.getExtentTest().log(Status.INFO, details);
    }

    /** Adds a green/passed line to the current test in the report. */
    public static void logPass(String details){
        ExtentManager.getExtentTest().log(Status.PASS, details);
    }

    /** Adds a line to the current test in the report. */
    public static void logFail(String details){
        // NOTE: this currently logs Status.PASS, so failures appear green.
        // The likely intent is Status.FAIL.
        ExtentManager.getExtentTest().log(Status.PASS, details);
    }


}
