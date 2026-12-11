package basics;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Counting how many times a character occurs in a string using a regex matcher: each
 * {@code find()} increments a counter. Run the main method to see the count of 't' in
 * "sutmit".
 */
public class Rough2 {


    public static void main(String[] args) {

        String str = "sutmit";
        String ptrn = "t";


        Pattern p = Pattern.compile(ptrn);
        Matcher m = p.matcher(str);
        int count = 0;
        while (m.find()) {
            count++;
            System.out.println(count);
        }
    }
}
