package basics.javapgms;

/**
 * Factorial via recursion: n! = n * (n-1)!.
 *
 * <p>NOTE: the base case is {@code n == 1}, so calling it with 0 (or a negative)
 * never terminates. A safer base case is {@code n <= 1}. This also overflows
 * int quickly (13! already exceeds Integer.MAX_VALUE).
 */
public class R19_FactorialRecursion {

    public static void main(String[] args) {

        System.out.println(recurssion(5));
    }

    public static int recurssion(int n){
        // Factorial base case (see class note about n == 0).
        if(n==1) return 1;
        return n* recurssion(n-1);
    }
}
