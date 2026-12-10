package basics.files_separator_windows_mac;

import java.io.File;

/**
 * Portable file paths: hard-coded Windows ("C:\\...") and Mac ("/Users/...") paths break on
 * the other OS. Build paths from {@code System.getProperty("user.home")} plus
 * {@link java.io.File#separator}, which yields the correct separator on any platform.
 */
public class FilesSeparatorDemo {

    public static void main(String[] args) {

        String path = "C:\\Users\\Sumit\\Downloads\\test.pdf"; //Windows

        //Mac
        //String path = "/Users/sumit/Downloads/test.pdf";

        //Solution
        String pathGlobal = System.getProperty("user.home")
                + File.separator
                + "Downloads"
                + File.separator
                + "test.pdf";

        System.out.println(pathGlobal);//C:\Users\sumit\Downloads\test.pdf  this would work on windows and mac

        String downloadDir =
                System.getProperty("user.home")
                        + File.separator
                        + "Downloads"; //C:\Users\sumit\Downloads

    }
}
