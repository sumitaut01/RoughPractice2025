package reporters;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;


/**
 * Quick smoke test: launches Chrome, sets a 10-second implicit wait, clears
 * cookies and opens a URL. Run the {@code demo} test via TestNG; note the driver
 * is never closed here (a real test would call {@code quit()}).
 */
public class Rough {

    @Test
    public void demo(){
        WebDriver driver=new ChromeDriver();

        // Implicit wait: retry locating an element for up to 10s before failing.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Clearing cookies starts each run from a clean session state.
        driver.manage().deleteAllCookies();
        driver.get("http://www.rediff.com");







    }
}
