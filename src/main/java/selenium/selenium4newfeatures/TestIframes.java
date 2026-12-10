package selenium.selenium4newfeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

/**
 * Nested iframe example on w3schools: switch into frame "iframeResult", then
 * into a nested frame by index. parentFrame() goes up one level, while
 * defaultContent() goes back to the top page.
 */
public class TestIframes {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_win_frames2");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		System.out.println(driver.findElements(By.tagName("iframe")).size());

		driver.switchTo().frame("iframeResult");
		driver.findElement(By.xpath("/html/body/button")).click();

		System.out.println(driver.findElements(By.tagName("iframe")).size());

		driver.switchTo().frame(1);
		// NOTE: frame(1) is inside the outer frame; if it is missing this throws.
		driver.findElement(By.xpath("//*[@id=\"nav_translate_btn\"]/i")).click();

		//driver.switchTo().defaultContent();
		//driver.switchTo().frame("iframeResult");
		// parentFrame() goes back one level (to the page containing iframeResult).
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("/html/body/button")).click();

		System.out.println(driver.findElements(By.tagName("iframe")).size());

	}

}
