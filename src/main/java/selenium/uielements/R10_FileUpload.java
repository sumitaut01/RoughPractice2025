package selenium.uielements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * File upload: sendKeys() with the absolute file path works for native
 * {@code <input type="file">} elements - no OS dialog is needed.
 *
 * <p>NOTE: the path is specific to this machine, and the Upload button is only
 * located (findElement) but never clicked.
 */
public class R10_FileUpload {
    @Test
    public void Demo() {

        WebDriver driver = new ChromeDriver();

        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.findElement(By.id("singleFileInput")).sendKeys("C:\\Users\\sumit\\Downloads\\composition_vs_aggregation.html");
        // NOTE: this only finds the button; it never clicks it.
        driver.findElement(By.xpath("//button[text()='Upload Single File']"));

        driver.quit();

    }
}
