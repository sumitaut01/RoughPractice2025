package karat;

import java.util.Arrays;
import java.util.List;

/**
 * Shows how to convert an immutable List into an array with {@code toArray()}, and the
 * difference between the plain call (returns an Object[]) and the sized form
 * {@code toArray(new String[0])}, which returns a properly typed String[]. Run main to
 * print the results.
 */
public class ListtoArray {

    public static void main(String[] args) {

        // List.of creates an immutable list containing exactly these strings
        List<String> ab = List.of("a", "b");
        System.out.println(Arrays.toString(ab.toArray()));
        System.out.println(ab.toArray().length);//2

        // Passing a zero-length array lets toArray() return a correctly typed String[]
        System.out.println(List.of("Neha", "Tia", "Julie").toArray(new String[0]).length);//3
        System.out.println(List.of("Neha", "Tia", "Julie").toArray(new String[]{}).length);//3
    }
}
