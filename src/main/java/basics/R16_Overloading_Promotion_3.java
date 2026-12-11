package basics;

/**
 * Overload resolution with widening: passing a {@code char} and a {@code byte} shows that
 * when there is no exact-match overload, the argument is promoted (byte -> int, char ->
 * int) to the next compatible overload. The trailing comment lists the full widening order.
 */
public class R16_Overloading_Promotion_3 {
//    Now What About byte, short, char?
//    These types are automatically promoted to int if there's no exact match.
    public static void main(String[] args) {

        R16_Overloading_Promotion_3 ol=new R16_Overloading_Promotion_3();
        byte b=1;
        short s=2;
        char c='C';

        ol.sum(c);//char has no char overload, so it widens to int -> "int version"
        ol.sum(b);//byte matches exactly -> "byte version"

    }

    public void sum(int x){
        System.out.println("int version");
    }

    public void sum(byte x){
        System.out.println("byte version");
    }

}



//🔸 Summary: Widening Order in Overloading
//        Type	Widening Promotion Order
//        byte	→ short → int → long → float → double
//        short	→ int → long → float → double
//        char	→ int → long → float → double
//        int	→ long → float → double
//        long	→ float → double
//        float	→ double