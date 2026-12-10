package basics.exceptiohandling;

/**
 * A try block may be followed by only {@code finally} (no catch): it compiles, the
 * finally still runs, and the exception then propagates up. Here the divide-by-zero
 * prints "finally printed" and then crashes main with ArithmeticException.
 */
public class R_XTryWithoutCatchPossibleIfFinallyisThere {

    public static void main(String[] args) {

        int a=10;
        int b=0;
        try{
            System.out.println(a/b);
        }
       finally {
            System.out.println("finally printed");
        }
        //finally printed
        //Exception in thread "main" java.lang.ArithmeticException: / by zero
        //	at basics.exceptiohandling.R_XTrywithoutCatchPossibleIfFinallyisThere.main(R_XTrywithoutCatchPossibleIfFinallyisThere.java:12)
    }
}
