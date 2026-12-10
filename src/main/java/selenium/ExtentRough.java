package selenium;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/**
 * Minimal ExtentReports usage: create a report, attach a Spark HTML reporter,
 * create a test, log a line, then {@code flush()} to write the file.
 *
 * <p>{@code flush()} is mandatory - without it the report is not written.
 * NOTE: the static fields are shared; cleaner to keep them local (as in
 * {@link #rough3()}).
 */
public class ExtentRough {

    static ExtentReports extentReports;
    static ExtentSparkReporter extentSparkReporter;
    static ExtentTest test;

    public static void main(String[] args) {
        extentReports=new ExtentReports();
        extentSparkReporter=new ExtentSparkReporter("myExtent.html");
        extentReports.attachReporter(extentSparkReporter);
        test = extentReports.createTest("mytest");
        test.log(Status.INFO, "someinfor");
        extentReports.flush();
    }

    public void Rought(){

      extentReports=new ExtentReports();
      extentSparkReporter=new ExtentSparkReporter("somehtml");
      extentReports.attachReporter(extentSparkReporter);
      ExtentTest test=extentReports.createTest("sometestname");
      test.log(Status.INFO,"someinfo");
      extentReports.flush();
    }

    public void rough3(){

        ExtentReports extentReports=new ExtentReports();

        ExtentSparkReporter extentSparkReporter=new ExtentSparkReporter("reports.html");

        extentReports.attachReporter(extentSparkReporter);

        ExtentTest test=extentReports.createTest("sometest");

        test.log(Status.INFO,"somedetails");

        extentReports.flush();

    }
}
