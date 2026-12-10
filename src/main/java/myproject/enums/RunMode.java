package myproject.enums;

/**
 * Where the tests run.
 * <ul>
 *   <li>{@code LOCAL}  - browser on this machine</li>
 *   <li>{@code REMOTE} - Selenium Grid / cloud provider</li>
 * </ul>
 * Selected by the {@code runmode} property in config.properties.
 */
public enum RunMode {
    LOCAL,
    REMOTE
}