package seleniummcp;

import org.openqa.selenium.By;

/**
 * MCP tool that clicks the element located by the supplied XPath in the shared browser.
 *
 * <p>Returns "Clicked" on success; a bad XPath throws NoSuchElementException, which is
 * intentionally not caught here.
 */
public class ClickTool {

    public String execute(String xpath) {

        DriverManager
                .getDriver()
                .findElement(By.xpath(xpath))
                .click();

        return "Clicked";
    }
}