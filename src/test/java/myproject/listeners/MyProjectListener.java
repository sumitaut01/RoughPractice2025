package myproject.listeners;

import myproject.Reporters.ExtentLogger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener that reacts to test lifecycle events.
 *
 * <p>Registered in {@code testngmyproject.xml}; TestNG calls these methods
 * automatically. Results are printed to the console and, for pass/fail, added
 * to the Extent report.
 */
public class MyProjectListener implements ITestListener {

     /** Called right before each @Test method starts. */
     public void onTestStart(ITestResult result) {

         System.out.println("Test has been started: onTestStart");
    }

    /** Called when a @Test method passes. */
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test has been Sucess: onTestSuccess");
        ExtentLogger.logPass("Test has been Sucess: onTestSuccess");
    }

    /** Called when a @Test method fails. */
    public void onTestFailure(ITestResult result) {
        System.out.println("Test has been failed: onTestFailure");
        ExtentLogger.logFail("Test has been failed: onTestFailure");
    }

    /** Called when a @Test method is skipped (e.g. dependsOnMethods failed). */
    public void onTestSkipped(ITestResult result) {
        // NOTE: the message says "onTestStart" - it is a copy/paste leftover.
        System.out.println("Test has been Skipped: onTestStart");
    }

     public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

     public void onTestFailedWithTimeout(ITestResult result) {
        this.onTestFailure(result);
    }

     /** Called once before the whole <test> tag starts. */
     public void onStart(ITestContext context) {

         System.out.println("Test has been started: onStart");
    }

     /** Called once after the whole <test> tag finishes. */
     public void onFinish(ITestContext context) {
         System.out.println("Test has been finished: onFinish");
    }
     
}
