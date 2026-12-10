package selenium.Hierachy_Rough.myunderstanding;

import selenium.mywebdriver.RemoteWebDriver;
import selenium.mywebdriver.SearchContext;
import selenium.mywebdriver.TakesScreenshot;
import selenium.mywebdriver.WebDriver;

interface ISearchContext {
    void findElement();
    void findElements();
}

 interface IJavaScriptExecutor{
    void executeScript();
 }

interface IWebDriver extends  ISearchContext{
    String getUrl();
}

interface IWebElement extends SearchContext, ITakesScreenShot {
    String click();
}

interface ITakesScreenShot{
    String getScreenShotAs();

}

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
