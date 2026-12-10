package basics.javapgms;

/**
 * Recursion practice: {@code print()} counts down 5..1, {@code printIncre()}
 * counts up 1..5 (the work happens after the recursive call unwinds).
 *
 * <p>{@code main} also prints the return value of {@code print()}, which is just
 * the base-case 1.
 */
public class RX_5to1Recursion {

    public static void main(String[] args) {

        System.out.println(print(5));

        printIncre(5);
    }

    static int print(int n) {

        if (n == 1) return 1;
        System.out.println(n);
        return print(n - 1);
        //5
        //4
        //3
        //2
        //1
    }

    static void printIncre(int n) {

        if (n == 0) return;
        print(n - 1);
        System.out.println(n);
//        1
//        4
//        3
//        2
//        5
//
    }
}
