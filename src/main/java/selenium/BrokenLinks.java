package selenium;

import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;

import io.restassured.RestAssured;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/**
 * @author Yadagiri Reddy
 * How to find Broken Links using Selenium WebDriver?
 */
/**
 * Broken-link checker with two implementations:
 * <ul>
 *   <li>{@code main} - raw {@link HttpURLConnection} per link,</li>
 *   <li>{@link #validateAllLinksOnPage()} - Rest Assured HEAD requests with a
 *       SoftAssert so every failure is collected.</li>
 * </ul>
 *
 * <p>NOTE: {@code main} builds a proxy pointing at host "hostname":80, which does
 * not exist, so every connection fails. Use {@code Proxy.NO_PROXY} instead. Also
 * {@code href} can be null (or mailto:/javascript:), the source of most
 * MalformedURLExceptions in this pattern.
 */
public class BrokenLinks {
	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/");
		Thread.sleep(5000);

		Set<String> brokenlinkUrls = new HashSet<String>();
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());

		for (WebElement link : links) {
			String linkURL = link.getAttribute("href");
			// BUG: "hostname" is not a real proxy host - use Proxy.NO_PROXY.
			Proxy proxy = new Proxy(java.net.Proxy.Type.HTTP, new InetSocketAddress("hostname", 80));
			URL url = new URL(linkURL);
			URLConnection urlConnection = url.openConnection(proxy);
			HttpURLConnection httpURLConnection = (HttpURLConnection) urlConnection;
			httpURLConnection.setConnectTimeout(5000);
			httpURLConnection.connect();
			if(httpURLConnection.getResponseCode() != 200)
			{
				brokenlinkUrls.add(linkURL);
			}
//				System.out.println(linkURL + " - " + httpURLConnection.getResponseMessage());
//			else
//				System.err.println(linkURL + " - " + httpURLConnection.getResponseCode() + " - " + httpURLConnection.getResponseMessage());

			httpURLConnection.disconnect();
		}

		driver.quit();

		for (String brokenLinkUrl : brokenlinkUrls) {
			System.err.println(brokenLinkUrl);
		}
	}

	@Test
	public void validateAllLinksOnPage() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/");

		SoftAssert softAssert=new SoftAssert();

		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		List<String> urls = allLinks.stream()
				.map(e -> e.getAttribute("href"))
				.filter(u -> u != null && !u.isEmpty())
				.toList();

		for (String link : urls) {
			int code = RestAssured
					.given()
					.relaxedHTTPSValidation()
					.when()
					.head(link)   //head is faster
					.then()
					.extract()
					.statusCode();

			softAssert.assertTrue(code < 400, "Broken link detected: " + link + " -> " + code);
		}

		softAssert.assertAll();
	}

}
