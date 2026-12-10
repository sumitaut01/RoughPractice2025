package basics.log4j;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

/**
 * Log4j 2 in a TestNG test: {@code LogManager.getLogger(Class)} creates a per-class logger and
 * {@code logger.info(...)} writes through whatever Log4j2 configuration is on the classpath.
 * This is the standard logging hook you would use instead of {@code System.out.println}.
 */
public class TestLog4j {

      private static final Logger logger = LogManager.getLogger(TestLog4j.class);

      @Test
      public void exampleTest() {
            logger.info("Starting the test...");
            // Your Selenium code here
            logger.info("Test completed.");
      }

}
