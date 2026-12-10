package basics.filehandling;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Character-based reading with {@link java.io.BufferedReader}: {@code readLine()} returns
 * one line at a time and null at end of file, so the {@code while} loop reads the whole
 * file. NOTE: the reader is never closed and "demo.txt" must exist (it is created by
 * {@link FileReaderDemo}).
 */
public class BufferedReaderDemo {

    public static void main(String[] args) throws IOException {

        BufferedReader reader=new BufferedReader(new FileReader("demo.txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);//firstsecond
        }
    }
}
