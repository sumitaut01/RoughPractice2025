package basics;

import org.apache.xmlbeans.ResourceLoader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Loading files from the classpath/resources folder with
 * {@code getClassLoader().getResourceAsStream(...)}. Unlike {@code Files.newInputStream},
 * this finds files bundled on the classpath (including nested folders like {@code level1/}),
 * then reads all bytes into a String. Run main to print the resource files' contents.
 */
public class ResourceLoaderFiles {

    public static void main(String[] args) throws IOException {


//        InputStream inputStream=ResourceLoader.class.getClassLoader().getResourceAsStream("demo.txt");
//
//        Files.newInputStream(Path.of("demo.txt"));


        // when file available in resources folder
        InputStream inputStream=ResourceLoader.class.getClassLoader().getResourceAsStream("resourceloaderfile.txt"); // reads from classpath, not the filesystem path
        System.out.println(new String(inputStream.readAllBytes())); // readAllBytes grabs the whole stream into a byte[]
        //this is line 1 of resourceloaderfile.txt
        //this is line 2 of resourceloaderfile.txt
        //this is line 3 of resourceloaderfile.txt


        InputStream inputStream2=ResourceLoader.class.getClassLoader().getResourceAsStream("level1//level1.txt"); // nested path inside resources
        System.out.println(new String(inputStream2.readAllBytes()));
        //this is line 1 of resourceloaderfile.txt
        //this is line 2 of resourceloaderfile.txt
        //this is line 3 of resourceloaderfile.txt


    }
}
