package basics.exceptiohandling;

import java.io.FileReader;
import java.io.IOException;

//What is Exception Chaining?
//        Exception chaining is the practice of wrapping one exception inside another to preserve the original cause of the error.
//        This is useful when:
//        You want to abstract low-level details but still retain root cause
//        You’re converting checked to unchecked or throwing a custom exception

/**
 * Exception chaining: catch an IOException and wrap it in a custom
 * {@link FileReadException} that passes the original as {@code cause}, preserving the
 * root cause.
 *
 * <p>BUG: the {@code finally} calls {@code reader.close()} even when
 * {@code new FileReader(...)} failed, so {@code reader} is still null - that throws a
 * NullPointerException that masks the real FileReadException. Put the close inside the
 * try-with-resources or null-check it.
 */
public class R7_XExceptionPropogation {

    public static void main(String[] args) throws FileReadException, IOException {
        readFile();

    }
    public static void readFile() throws FileReadException, IOException {
        FileReader reader=null;
        try {
             reader = new FileReader("data.txt");
        } catch (IOException e) {
            throw new FileReadException("Failed to read file", e);
        }
        finally {
       reader.close();
        }

    }
}

//    Exception in thread "main" basics.exceptiohandling.FileReadException: Failed to read file
//        at basics.exceptiohandling.R7_XExceptionPropogation.readFile(R7_XExceptionPropogation.java:16)
//        at basics.exceptiohandling.R7_XExceptionPropogation.main(R7_XExceptionPropogation.java:9)

    class FileReadException extends Exception {
        public FileReadException(String message, Throwable cause) {
            super(message, cause);
        }
    }
