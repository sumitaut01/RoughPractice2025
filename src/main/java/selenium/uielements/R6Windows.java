package selenium.uielements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

/**
 * Window/tab switching example.
 *
 * <p>getWindowHandle() returns the current window's id; getWindowHandles()
 * returns all open window ids. After clicking "New Tab", the code finds the id
 * that is not the parent and switches to it.
 *
 * <p>NOTE: comparing with {@code contains()} instead of {@code equals()} works
 * for handle ids in practice but is fragile; use equals.
 */
public class R6Windows {

    @Test
    public void Test(){

        String url="https://testautomationpractice.blogspot.com/";
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get(url);

        System.out.println(driver.getTitle());//parent window title
        String sParent= driver.getWindowHandle();
       WebElement ele= driver.findElement(By.xpath("//button[contains(text(),'New Tab')]"));
       ele.click();//opens a second window/tab

       // Window handle order is not guaranteed, so scan for the non-parent id.
       Set<String> sHandles=driver.getWindowHandles();
       String sChild="";
       for(String s:sHandles){
           if(!s.contains(sParent)){
               sChild=s;
               break;
           }
       }

       driver.switchTo().window(sChild);

        System.out.println(driver.getTitle());//child window title

        driver.quit();

    }

}
