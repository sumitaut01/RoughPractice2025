package basics.filehandling;

import org.testng.annotations.Test;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Quick write-then-read round trip with FileWriter/FileReader: writes "this is it" to
 * fw.txt then opens a FileReader. NOTE: the reader is never read or closed - the file
 * handle leaks; use try-with-resources and actually read the contents.
 */
public class Rough {

    @Test
    public void WriteReader() throws IOException {

        FileWriter fw=new FileWriter("fw.txt");
        fw.write("this is it");
        fw.close();

        FileReader reader=new FileReader("fw.txt");

    }
}
