package basics.filehandling;

import java.io.*;
import java.util.Arrays;

import java.io.*;
import java.util.Arrays;

/**
 * Binary I/O: {@link java.io.FileInputStream} reads raw bytes, so
 * {@code readAllBytes()} slurps the whole file and {@code Arrays.toString} prints the
 * numeric byte values. Reads the project's pom.xml. NOTE: the imports are duplicated.
 */
public class InputStreamDemo {
    public static void main(String[] args) {
        File file = new File("pom.xml");

        try (InputStream inputStream = new FileInputStream(file)) {
            byte[] bytes = inputStream.readAllBytes(); // Read entire file
            System.out.println(Arrays.toString(bytes));
        } catch (Exception e) {
            System.out.println("Some Exception: " + e.getMessage());
        }
    }
}
