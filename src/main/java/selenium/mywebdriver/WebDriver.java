package selenium.mywebdriver;

/**
 * Practice stub of {@code org.openqa.selenium.WebDriver}: extends SearchContext
 * and adds navigation plus a nested Options interface (cookies, window, timeouts
 * in the real API).
 */
public interface WebDriver extends SearchContext {

	public void get(String url);
	public void getCurrenturl(String url);
    public void getPageSource();

    public interface Options{
    	public void addCookie(String cookie);

    }
}
