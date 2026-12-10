package selenium.selenium4newfeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import java.time.Duration;

/**
 * Selenium 4 relative locators: find an element based on its position relative
 * to another element (above, below, toLeftOf, toRightOf, near).
 *
 * <p>Here we find the {@code <input>} that sits above the {@code <Select>}
 * element and type into it. Relative locators are handy when the element has
 * no stable id or class.
 */
public class R2_RelativeLocators {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();

        // Implicit wait: applies to every findElement call.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.way2automation.com/way2auto_jquery/index.php");

        // input box above Select WebElement
        driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.tagName("Select"))).sendKeys("hi");
        Thread.sleep(4000); // demo only - use explicit waits in real tests
        driver.quit();


//        driver.findElement(RelativeLocator.with(By.tagName("input")).below()
//                driver.findElement(RelativeLocator.with(By.tagName("input")).straightAbove()
//                        driver.findElement(RelativeLocator.with(By.tagName("input")).near()
//                                driver.findElement(RelativeLocator.with(By.tagName("input")).straightBelow()
//                                        driver.findElement(RelativeLocator.with(By.tagName("input")).straightLeftOf()
//                                                driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf()
//                                                        driver.findElement(RelativeLocator.with(By.tagName("input")).
    }
}
