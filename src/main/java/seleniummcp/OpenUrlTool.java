package seleniummcp;

/**
 * MCP tool that navigates the shared browser to a URL.
 *
 * <p>Reuses the single lazy ChromeDriver from {@link DriverManager} and returns a short
 * confirmation string for the MCP client.
 */
public class OpenUrlTool {

    public String execute(String url) {

        DriverManager
                .getDriver()
                .get(url);

        return "Opened : " + url;
    }
}