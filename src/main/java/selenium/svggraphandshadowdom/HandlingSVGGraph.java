package selenium.svggraphandshadowdom;

// name and local-name can be used for svg elements
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * SVG and graph handling.
 *
 * <p>SVG elements are in a different namespace, so normal XPath like {@code //svg}
 * does not match. Use {@code name()} or {@code local-name()} instead, e.g.
 * {@code //*[local-name()='circle']}. The demo hovers each chart point and reads
 * the tooltip value.
 *
 * <p>NOTE: the wait uses {@code Duration.ZERO} (practically no wait, so the
 * preceding 5s sleep does the real waiting), and the driver is never quit.
 */
public class HandlingSVGGraph {

	public static void main(String[] args) throws InterruptedException {

		//WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.covid19india.org/");

		Thread.sleep(5000);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ZERO);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[2]/div[1]/div[4]/div[2]/div/div[9]/div[1]"))).click();
		//driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[1]/div[4]/div[2]/div/div[9]/div[1]")).click();

		// name()/local-name() are required for SVG nodes; [6] picks the sixth chart.
		List<WebElement> graphPoints = driver.findElements
				(By.xpath("(//*[name()='svg' and @preserveAspectRatio='xMidYMid meet'])[6]//*[local-name()='circle']"));

		Actions action = new Actions(driver);
		// Hover each point so its tooltip is rendered, then read the stat value.
		for(WebElement point: graphPoints) {
			action.moveToElement(point).perform();
			System.out.println(driver.findElement(By.xpath("//div[@class='stats is-confirmed']/div/h2")).getText());

		}

	}

}
