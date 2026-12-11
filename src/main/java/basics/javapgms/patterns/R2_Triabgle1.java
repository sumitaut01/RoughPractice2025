package basics.javapgms.patterns;

/**
 * Left-aligned right triangle of stars: row i prints i+1 stars.
 * <pre>
 * *
 * **
 * ***
 * </pre>
 */
public class R2_Triabgle1 {

    public static void main(String[] args) {
        // Outer loop: row 0, 1, 2 (three rows total).
        for (int i = 0; i < 3; i++) {
            // Inner loop: row i prints i+1 stars, growing by one each row.
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            // End the row.
            System.out.println("");
        }
    }
}

/*
 *
 **
 ***
 */
