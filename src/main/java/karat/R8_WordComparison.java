package karat;

import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Compares two documents word-by-word and returns a list of [original, edited] pairs for
 * every position where the words differ. Handles null input and different-length texts.
 * Run the four TestNG tests to see the edge cases.
 */
public class R8_WordComparison {


    public static List<List<String>> findDocChanges(String original, String edited) {
        // List of differences (each entry is an [originalWord, editedWord] pair)
        List<List<String>> diff = new ArrayList<>();
        // Treat null like an empty document so the comparison below can still run
        if (Objects.isNull(original)) original = "";
        if (Objects.isNull(edited)) edited = "";


        // Split into words; an empty string yields an empty array instead of [""]
        String[] arrOriginal = original.isEmpty() ? new String[0] : original.trim().split("\\s+");
        String[] arrEdited = edited.isEmpty() ? new String[0] : edited.trim().split("\\s+");

        // Iterate over the longer document; missing words on the shorter side become ""
        int looping_length = Math.max(arrOriginal.length, arrEdited.length);

        for (int i = 0; i < looping_length; i++) {

            String oWord = i < arrOriginal.length ? arrOriginal[i] : "";
            String oEdited = i < arrEdited.length ? arrEdited[i] : "";
            if (!String.valueOf(oWord).equals(oEdited)) {
                diff.add(List.of(oWord, oEdited)); // record only the positions that changed
            }
        }
        return diff;
    }


    @Test
    public void testHappy() {
        String original = " this has ";
        String edited = "this has";
        System.out.println(findDocChanges(original, edited));//[]
    }
    @Test
    public void testLengthMismatch() {
        String original = " this has to end now";
        String edited = "this wont to end";
        System.out.println(findDocChanges(original, edited));
    }

    @Test
    public void testnull() {
        String original = null;
        String edited = "this has";
        System.out.println(findDocChanges(original, edited));//[[, this], [, has]]
    }


    @Test
    public void testnullboth() {
        String original = null;
        String edited = null;
        System.out.println(findDocChanges(original, edited));//
    }
}
