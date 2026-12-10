package basics.bitwiseoperator;

/**
 * Bitwise OR ({@code |}): result bit is 1 if EITHER input bit is 1.
 * {@code 3 | 6} = 7 (0011 | 0110 = 0111). ORing a number with itself returns itself.
 */
public class R2_OrOperator {

    //bitwise or | either digit if 1 then result is 1
   //        3   0000000000000011
   //        6   0000000000000110
    public static void main(String[] args) {

        System.out.println( 3|6);//7==>0111

        //oring same
        System.out.println(3|3);//3

    }
}
