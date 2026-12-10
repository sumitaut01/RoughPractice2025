package basics.filehandling;

import java.io.FileWriter;
import java.io.IOException;

/**
 * {@link java.io.FileWriter} basics: writes text directly to a file, overwriting it if it
 * already exists. It is not buffered, so for large or repeated writes prefer a
 * {@link java.io.BufferedWriter} (see {@link BuffereWriterDemo}).
 */
public class FileWriterDemo {

    public static void main(String[] args) {

//        Overwrites file if it already exists
//        Not buffered — not ideal for large or repeated writes

       try (FileWriter writer=new FileWriter("out.txt")){
           writer.write("Hello from FileWriter!");

       } catch (IOException e) {
           e.printStackTrace();
       }

    }
}
