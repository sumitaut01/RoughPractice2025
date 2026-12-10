package basics.filehandling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Read a whole file as a String with the modern NIO API
 * ({@code Files.readString(Paths.get(...))}), the simplest one-liner for small text files.
 * Reads "byteArrayResponse.json" from the working directory and prints it. NOTE: the
 * method name starts with a capital letter (unconventional) and the RestAssured
 * {@code given()} line is commented out.
 */
public class FilesNio {

    public static void main(String[] args) throws IOException {

        FilesNio(); //{ "id": 1, "name": "Sumit" }
    }

    public static void FilesNio() throws IOException {
        String payload = Files.readString(Paths.get("byteArrayResponse.json"));

        //given().body(payload).post("/users");
        System.out.println(payload);
    }
}
