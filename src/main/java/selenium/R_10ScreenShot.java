package selenium;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

/**
 * Screenshot examples.
 *
 * <p>{@code getScreenshotAs(OutputType.FILE)} returns a temp file that is copied
 * to {@code test.png} in the project root. BASE64 returns the image as text,
 * useful for embedding in reports.
 */
public class R_10ScreenShot {

    public static void main(String[] args) throws IOException, InterruptedException {

        WebDriver driver = new ChromeDriver();

        By lnkJoin = By.xpath("//a[contains(text(),'Join us!')]");
        By lnkAll = By.xpath("//a");

        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.get("https://www.selenium.dev/");
        JavascriptExecutor js=(JavascriptExecutor)driver;

        TakesScreenshot tsc = (TakesScreenshot) driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        File srcFile = tsc.getScreenshotAs(OutputType.FILE);
        // Saves into the working directory (project root).
        File dest = new File("test.png");
        FileUtils.copyFile(srcFile,dest);

        System.out.println(driver.findElement(lnkJoin).getText());
        System.out.println("---------------------------------------");
        Thread.sleep(5000);
        driver.findElements(lnkAll).forEach(ele -> System.out.println(ele.getText()));

        System.out.println(js.executeScript("return document.title"));
        driver.quit();

    }

    @Test
    public void Rough(){

        WebDriver driver = new ChromeDriver();
        String image=((TakesScreenshot)driver).getScreenshotAs(OutputType.BASE64);

    }
}
