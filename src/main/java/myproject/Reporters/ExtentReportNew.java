package myproject.Reporters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/**
 * Wires ExtentReports to an HTML file named {@code Report.html} in the project
 * root and manages the report lifecycle:
 * <ol>
 *   <li>{@link #init()} once per suite (called from BaseTest @BeforeSuite)</li>
 *   <li>{@link #createTest(String)} before each test method</li>
 *   <li>{@link #flush()} once per suite (called from BaseTest @AfterSuite)</li>
 * </ol>
 * The current test entry is kept in {@link ExtentManager} as a ThreadLocal so
 * parallel tests do not overwrite each other's log entries.
 */
public class ExtentReportNew {
    // One report for the whole run, and one HTML file to write it to.
    static ExtentReports reports=new ExtentReports();
    static ExtentSparkReporter extentSparkReporter=new ExtentSparkReporter("Report.html");

    /**
     * Attaches the HTML writer to the report. Must be called before any test.
     */
    public static void init() {
        reports.attachReporter(extentSparkReporter);
    }

    /**
     * Creates a named node (one row) in the report for the given test and makes
     * it available through {@link ExtentManager} for logging.
     */
    public static void createTest(String sTestName){
        ExtentTest test=reports.createTest(sTestName);
        ExtentManager.setExtentTest(test);

    }

    /**
     * Writes everything collected so far to {@code Report.html}.
     * Call this exactly once, at the end of the suite.
     */
    public static void flush(){
        reports.flush();
    }

}
