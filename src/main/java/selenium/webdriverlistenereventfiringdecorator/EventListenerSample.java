package selenium.webdriverlistenereventfiringdecorator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;

/**
 * Selenium 4 event listener demo.
 *
 * <p>{@link EventFiringDecorator} wraps a driver and forwards every action
 * (click, get, sendKeys, quit...) to a {@link WebDriverListener}. Here that is
 * {@link MyListener}, which prints what happened. This is the modern replacement
 * for the old {@code EventFiringWebDriver}.
 *
 * <p>NOTE: the hard-coded credentials are placeholders and Gmail's DOM/flow may
 * change, so this is illustrative rather than a stable test.
 */
public class EventListenerSample {

	public static void main(String[] args) {

		WebDriver webdriver = new ChromeDriver();
		WebDriverListener listener = new MyListener();
		// Decorate the real driver so every call is reported to the listener.
		WebDriver driver = new EventFiringDecorator<WebDriver>(listener).decorate(webdriver);
		driver.get("http://gmail.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.id("identifierId")).sendKeys("trainer@way2automation.com");
		driver.findElement(By.xpath("//*[@id=\"identifierNext\"]/div/button/span")).click();
		driver.findElement(By.xpath("//*[@id=\"password\"]/div[1]/div/div[1]/input")).sendKeys("password");
		driver.quit();

	}

}
