package myproject.enums;

/**
 * Remote Selenium Grid providers supported in REMOTE run mode.
 * The value is read from the {@code remoteprovider} property and mapped to a
 * matching {@code gridUrl*} property by
 * {@link myproject.driverfactory.DriverFactory}.
 */
public enum RemoteProvider {
    AWS,
    AZURE,
    GITHUB,
    DOCKER // not wired up in DriverFactory yet
}