package basics.bitwiseoperator;

/**
 * this is test
 */

//if bits are different then 1
//same bits then 0
//        3   0000000000000011
//        6   0000000000000110
//---------------------------------
// 0101

import org.testng.annotations.Test;

/**
 * ssssss
 */
/**
 * Bitwise XOR ({@code ^}): result bit is 1 when the input bits DIFFER, 0 when they are
 * the same. {@code 3 ^ 6} = 5 (0011 ^ 0110 = 0101).
 *
 * <p>Handy properties: {@code a ^ a = 0}, {@code a ^ 0 = a}, and XOR is commutative and
 * associative (the basis of "find the single odd-occurring element" tricks).
 *
 * <p>NOTE: the stray {@code @Test} import and the empty Javadoc blocks are leftovers,
 * not used by this main-only class.
 */
public class R3_XOR {
    public static void main(String[] args) {
        System.out.println(3 ^ 6);//5==>0101

        // XOR  ^ on same number will give you 0
        System.out.println(3 ^ 3);//0

        /*

        🔑 XOR properties

a ^ a = 0

a ^ 0 = a

XOR is commutative & associative (order doesn’t matter)
         */
    }

}
