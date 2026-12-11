package basjcs.javapgms.patterns;

/**
 * Solid 3x3 square of stars.
 *
 * <p>NOTE: the package declaration says {@code basjcs...} (typo) which does not
 * match the folder {@code basics/javapgms/patterns}. It still compiles because the
 * package name is only metadata, but it belongs in the {@code basics} package.
 */
public class R1_Sqr {

    public static void main(String[] args) {
        // Outer loop: each pass prints one row of the square.
        for (int i = 0; i < 3; i++) {
            // Inner loop: print three stars side by side on the current row.
            for (int j = 0; j < 3; j++) {
                System.out.print("*");
            }
            // End the row.
            System.out.println("");
        }
    }
}

/*
 ***
 ***
 ***
 */
