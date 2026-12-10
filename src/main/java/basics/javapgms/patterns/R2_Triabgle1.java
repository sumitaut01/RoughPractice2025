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
        for (int i = 0; i< 3; i++) {
            for (int j = 0; j <= i; j++) {

                System.out.print("*");

            }
            System.out.println("");

        }
    }
}

/*
 *
 **
 ***
 */
