package basics.exceptiohandling;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

/**
 * A try-with-resources may omit {@code catch} and {@code finally} entirely: the
 * resource is closed automatically and any exception propagates. That is why
 * {@code main} declares {@code throws IOException}. (The empty FileReader path is just
 * a placeholder.)
 */
public class R_XOnlyTryWorksWithTryWithResources {
    //Notice below
    public static void main(String[] args) throws IOException {
        try(Reader r=new FileReader(""))
        {
            //some logic
        }
    }
}
