package myproject.enums;

/**
 * Browsers supported by {@link myproject.driverfactory.DriverFactory}.
 * The value is read from the {@code browser} property in config.properties.
 */
public enum BrowserType {
    CHROME,
    FIREFOX,
    EDGE // declared for completeness; DriverFactory does not start Edge yet
}
