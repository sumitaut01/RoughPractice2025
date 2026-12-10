package selenium;

import org.openqa.selenium.SearchContext;

/**
 * Practice interface mimicking Selenium's WebDriver hierarchy.
 *
 * <p>NOTE: the real interface returns a String from getPageSource() and has
 * getCurrentUrl(); the signatures here are simplified/typo'd.
 */
public interface myWebDriver extends SearchContext {
	public void get(String url);
	public void getCurrenturl(String url);
    public void getPageSource();
    public interface Options{
    	public void addCookie(String cookie);

    }
}
