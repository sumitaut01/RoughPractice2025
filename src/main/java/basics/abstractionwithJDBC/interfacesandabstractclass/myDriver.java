package basics.abstractionwithJDBC.interfacesandabstractclass;

import org.openqa.selenium.WebDriver;

/**
 * Small abstraction mirroring Selenium's own {@code WebDriver} interface: a factory-style
 * {@code getDriver()} plus a {@code waitTime} constant (interface fields are implicitly
 * {@code public static final}).
 */
public interface myDriver {

    int waitTime=10;
    public WebDriver getDriver();

}
