/**
 * ENTIRELY COMMENTED OUT - reference copy only (not compiled).
 *
 * <p>Preserved from another project: a small {@code ScreenShotUtils} helper that captures
 * the current page as a BASE64 string (typically for embedding in reports).
 */
//package com.utils.seleniumutils;
//
//import com.driver.DriverManager;
//import com.reporters.ExtentLogger;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//
//import static com.google.common.base.Throwables.getStackTraceAsString;
//
//public final class ScreenShotUtils {
//    public static String getScreenShot() {
//        try {
//            return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BASE64);
//        } catch (Exception oEx) {
//            ExtentLogger.logFail("Error while getting screenshot. "+getStackTraceAsString(oEx));
//            return "";
//        }
//    }
//}
//
