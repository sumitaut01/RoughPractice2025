package selenium;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

/**
 * Wait for a file download to finish by polling the filesystem, not the browser.
 *
 * <p>Chrome saves the file independently of WebDriver, so there is no page event
 * to wait for. {@link FluentWait} over a {@link File} checks existence/readability
 * every 2s for up to 5 minutes.
 *
 * <p>NOTE: the download path is hard-coded to a macOS "naveenautomationlabs" home
 * directory and Chrome's default download folder is not configured, so the file
 * will not land there on another machine. Set prefs download.default_directory
 * (see {@code ChromeOptionsDemo}) to match.
 */
public class FileDownload {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://get.jenkins.io/windows-stable/2.426.1/jenkins.msi");
		String downloadPath = "/Users/naveenautomationlabs/Downloads"; // hard-coded (see note)
		String fileName = "jenkins.msi";
		File file = new File(downloadPath, fileName);

		FluentWait<File> wait = new FluentWait<File>(file)
				.withTimeout(Duration.ofMinutes(5))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(Exception.class)
				.withMessage("file is not downloaded");

		try {
			boolean isDownloaded = wait.until(f -> f.exists() && f.canRead());

			if (isDownloaded) {
				System.out.println("file is completely 100% downloaded");
			}

		} catch (TimeoutException e) {
			System.out.println("file is not completely  downloaded");

		}

		driver.quit();

	}

	@Test
	public void rough(){
		File file = new File("vvv");
		FluentWait<File>  fluentWait=new FluentWait<File>(file);

		fluentWait.pollingEvery(Duration.ofSeconds(10))
				.ignoring(Exception.class)
				.withTimeout(Duration.ofSeconds(20))
				.withMessage("Waiting");
		fluentWait.until(
				f->f.exists() && f.canRead());
	}

}
