package basics.bitwiseoperator;

/**
 * Bitwise AND ({@code &}): result bit is 1 only when BOTH input bits are 1.
 * {@code 3 & 6} = 2 (binary 0011 & 0110 = 0010). ANDing a number with itself returns
 * the number unchanged.
 */
public class R1_AndOperator {

//    If both input bits are 1 then only result is 1.
//    It works on binary representations
//    & is used
//    Eg.
//        3   0000000000000011
//        6   0000000000000110
//    -------------------------------
//                        0010

    public static void main(String[] args) {
        System.out.println( 3&6);//2==>0010

        //anding same number
        System.out.println(3&3);

    }

}
