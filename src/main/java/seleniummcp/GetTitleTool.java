package seleniummcp;

/**
 * MCP tool that returns the current page title from the shared browser.
 *
 * <p>Delegates to {@link DriverManager#getDriver()} so all tools share one browser session.
 */
public class GetTitleTool {

    public String execute() {

        return DriverManager
                .getDriver()
                .getTitle();
    }
}