package basics.abstractionwithJDBC.interfacesandabstractclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Concrete implementation of the {@link myDriver} interface: supplies a
 * {@link ChromeDriver}. Demonstrates programming to an interface so the concrete driver
 * can be swapped (Firefox, remote, etc.) without changing callers.
 */
public class InterfaceImplementor implements  myDriver {

    public static void main(String[] args) {

    }

    @Override
    public WebDriver getDriver() {
        return new ChromeDriver();
    }
}
