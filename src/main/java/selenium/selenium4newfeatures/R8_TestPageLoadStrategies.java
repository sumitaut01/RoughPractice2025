package selenium.selenium4newfeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Page-load strategy experiment.
 *
 * <p>NORMAL waits for full load, EAGER stops at DOMContentLoaded, NONE returns
 * immediately. NOTE: with NONE the page may not be ready, so the immediate
 * findElement/click can fail unless an explicit wait is added.
 */
public class R8_TestPageLoadStrategies {

	public static void main(String[] args) {

		ChromeOptions opt = new ChromeOptions();
		// Uncomment one strategy at a time to compare timings.
		//opt.setPageLoadStrategy(PageLoadStrategy.NORMAL);//6132
		//opt.setPageLoadStrategy(PageLoadStrategy.EAGER);//5859
		opt.setPageLoadStrategy(PageLoadStrategy.NONE);//6175

		long start = System.currentTimeMillis();

		WebDriver driver = new ChromeDriver(opt);
		driver.get("http://flipkart.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("/html/body/div[2]/div/div/button")).click();
		driver.quit();
		long stop = System.currentTimeMillis();
		System.out.println(stop-start);

	}

}
