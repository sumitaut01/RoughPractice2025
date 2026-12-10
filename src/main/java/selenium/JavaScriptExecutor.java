package selenium;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

/**
 * JavascriptExecutor examples: click via JS and take a screenshot.
 *
 * <p>NOTE: main uses a placeholder XPath and never navigates, so it fails as
 * written. The test method shows alert()/console.log() calls.
 */
public class JavaScriptExecutor {

    public static void main(String[] args) throws IOException {

        WebDriver driver;
        driver=new ChromeDriver();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        WebElement button= driver.findElement(By.xpath("somexpth"));
        // Click an element using JavaScript (works even if it is covered).
        js.executeScript("arguments[0].click();", button);

        TakesScreenshot sc=(TakesScreenshot) driver;
        File file=sc.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file, new File("D:\\Resurrection 2025.png"));
        driver.quit();
    }

    @Test
    public void Rough(){

        WebDriver driver;
        driver=new ChromeDriver();
        JavascriptExecutor js=(JavascriptExecutor)driver;

        driver.get("https://www.rediff.com/");

        js.executeScript("alert('message sent from selenium')");
        js.executeScript("console.log('message sent from selenium')");

        System.out.println("wait");

        driver.quit();

    }

}
