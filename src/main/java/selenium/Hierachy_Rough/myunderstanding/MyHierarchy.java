package selenium.Hierachy_Rough.myunderstanding;

import selenium.mywebdriver.RemoteWebDriver;
import selenium.mywebdriver.SearchContext;
import selenium.mywebdriver.TakesScreenshot;
import selenium.mywebdriver.WebDriver;

// Mimics Selenium's SearchContext: the root interface every driver implements.
interface ISearchContext {
    void findElement();
    void findElements();
}

 interface IJavaScriptExecutor{
    void executeScript();
 }

// A driver "is a" search context and also knows its URL.
interface IWebDriver extends  ISearchContext{
    String getUrl();
}

// A web element is both searchable and screenshot-capable (mirrors the real IWebElement).
interface IWebElement extends SearchContext, ITakesScreenShot {
    String click();
}

interface ITakesScreenShot{
    String getScreenShotAs();

}

// One class implements several interfaces at once, just like the real RemoteWebDriver.
class CRemoteWebDriver implements  ISearchContext,IWebDriver,IJavaScriptExecutor,ITakesScreenShot{
    @Override
    public void findElement() {

    }

    @Override
    public void findElements() {

    }

    @Override
    public void executeScript() {

    }

    @Override
    public String getUrl() {
        return null;
    }

    @Override
    public String getScreenShotAs() {
        return null;
    }
}

// Chrome is reached through two layers of inheritance: CChromeDriver -> CChromiumDriver -> CRemoteWebDriver.
class CChromiumDriver extends CRemoteWebDriver {

}

class CChromeDriver extends CChromiumDriver{

}

/**
 * A hand-built model of Selenium's hierarchy to show how the pieces fit.
 *
 * <p>{@code IWebDriver} extends {@code ISearchContext}, {@code CChromiumDriver}
 * extends {@code CRemoteWebDriver}, and {@code CChromeDriver} extends
 * {@code CChromiumDriver}. Interfaces are combined via multiple inheritance, just
 * like the real RemoteWebDriver implements WebDriver, JavascriptExecutor,
 * TakesScreenshot and more.
 */
public class MyHierarchy {
    public static void main(String[] args) {
        CRemoteWebDriver remoteWebDriver=new CRemoteWebDriver();
        IWebDriver webDriver=new CChromeDriver();
        System.out.println(((ITakesScreenShot) webDriver).getClass().descriptorString());
        ((ITakesScreenShot) webDriver).getScreenShotAs();

    }

}
