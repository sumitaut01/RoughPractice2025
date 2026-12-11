package karat;

import java.util.Objects;

/**
 * Lower-cases every character in a char array in place, returning null or an empty array
 * for null/empty input. The main method shows that {@code Character.toLowerCase(null)}
 * throws a NullPointerException (a null Character unboxed to char).
 */
public class R4_ConvertLowerCase {


    public static void main(String[] args) {

        Character ch = null;
        System.out.println(ch);
        System.out.println(Character.toLowerCase(ch)); // NPE: unboxing null Character to char

        System.out.println(ch);


    }


    public static char[] testCharacters(char[] inputChars) {
        if (Objects.isNull(inputChars)) {
            return null; // nothing to process
        } else if (inputChars.length == 0) {
            return new char[]{}; // empty input -> empty result (not null)
        }
        for (int i = 0; i < inputChars.length; i++) {
            inputChars[i] = Character.toLowerCase(inputChars[i]); // modify the array in place
        }
        return inputChars;
    }
}
