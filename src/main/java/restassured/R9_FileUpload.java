package restassured;

import java.io.File;

import static io.restassured.RestAssured.given;

/**
 * Multipart file-upload example.
 *
 * <p>Each multiPart(...) call adds a file part to the form data. NOTE: no base
 * URI is configured, so the relative "/upload" will fail until one is added.
 */
public class R9_FileUpload {

    //multipart(
    //

    public static void main(String[] args) {

        // File names are relative to the working directory.
        given().multiPart("file1", new File("a.txt"))
                .multiPart("file2", new File("b.txt"))
                .post("/upload");
    }
}
