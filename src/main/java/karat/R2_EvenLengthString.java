package karat;

import java.util.Objects;

/**
 * Splits a sentence on whitespace and prints only the words that have an even number of
 * characters, with null and empty-input guards. Run main to print "this is null" from the
 * sample sentence.
 */
public class R2_EvenLengthString {

    public static void main(String[] args) {

        String s="this is spart and null";
        System.out.println(printEven(s));//this is null

    }


    public static String printEven(String s) {
        Objects.requireNonNull(s); // throw early if the sentence is null

        String[] arrsplitStr = s.split("\\s+"); // split on one or more spaces/tabs
        if (arrsplitStr.length == 0) return "";

        String result = "";

        for (int i = 0; i < arrsplitStr.length; i++) {
            if ((arrsplitStr[i].length() % 2) == 0) { // even length => even number of chars
                System.out.print(result + arrsplitStr[i] + " ");
            }
        }
        return result;//
    }
}
