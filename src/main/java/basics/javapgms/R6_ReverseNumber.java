package basics.javapgms;

import org.testng.annotations.Test;

/**
 * Reverse the digits of a number.
 *
 * <p>BUG (intentional in this practice file): both methods start rev at
 * Integer.MIN_VALUE instead of 0, so they print a large negative number rather
 * than 2345. A correct version would use {@code int rev = 0;}.
 */
public class R6_ReverseNumber {

    public static void main(String[] args) {
        int num = 5432;
        int rev = Integer.MIN_VALUE;

        while (num > 0) {
            rev = rev * 10 + num % 10; // extract last digit and build reverse
            num = num / 10; // remove last digit
        }

        System.out.println(rev); // Output: 2345
    }

    @Test
    public void Rough(){
        // Same logic as main (including the Integer.MIN_VALUE bug).
        int num = 5432;
        int rev = Integer.MIN_VALUE;
        while(num>0){
         rev=rev*10 +num%10;
         num=num/10;
        }

        System.out.println(rev);

    }
}
