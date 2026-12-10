package myproject.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Loads key/value settings from {@code src/test/resources/config.properties}
 * once per JVM, then serves them through {@link #get(String)}.
 *
 * <p>Example usage: {@code ConfigReader.get("browser")} returns "chrome".
 */
public class ConfigReader {
    // One shared Properties object for the whole JVM.
    private static Properties properties = new Properties();

    static {
        // Runs once, the first time this class is referenced.
        // NOTE: the path is relative to the project root, so tests must be
        // launched from the project directory (Maven does this automatically).
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Config file not found: " + e.getMessage());
        }
    }

    /**
     * Returns the value for the given key, or {@code null} if it is missing.
     */
    public static String get(String key) {
        return properties.getProperty(key);
    }
}
