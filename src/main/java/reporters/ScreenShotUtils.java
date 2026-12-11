package reporters;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.testng.annotations.Test;

import static com.google.common.base.Throwables.getStackTraceAsString;

/**
 * Captures the current browser window as a Base64 string for embedding into the
 * Extent report. Returns an empty string on failure so reporting never crashes.
 */
public final class ScreenShotUtils {
    public static String getScreenShot() {
        try {
            // The driver is cast to TakesScreenshot because that interface exposes
            // getScreenshotAs(); Base64 output embeds directly into the HTML report.
            return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BASE64);

        } catch (Exception oEx) {
            ExtentLogger.logFail("Error while getting screenshot. "+getStackTraceAsString(oEx));
            return "";
        }
    }





    //Rough Ignore



}









