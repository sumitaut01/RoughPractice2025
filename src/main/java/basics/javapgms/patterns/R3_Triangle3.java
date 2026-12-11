package basics.javapgms.patterns;

/**
 * Inverted left-aligned triangle: row i prints {@code n - i} stars.
 * <pre>
 * ***
 * **
 * *
 * </pre>
 */
public class R3_Triangle3 {

    public static void main(String[] args) {
        int n = 3; // triangle size; also the first row's width
        // Outer loop: each row prints one fewer star than the previous.
        for (int i = 0; i < 3; i++) {
            // Inner loop: start at column i so the row shrinks each time.
            for (int j = i; j < n; j++) {
                System.out.print("*");
            }
            // End the row.
            System.out.println("");
        }
    }
}

/*

 ***
 **
 *

 */
