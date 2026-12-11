package basics;

/**
 * Increment/decrement operators: post-increment ({@code a++}) uses the old value first,
 * then increments, whereas pre-increment ({@code ++a}) increments first, then uses the new
 * value. Run the main method and inspect the commented values.
 */
public class Rx_IncrementDecOperatorsXOR {

    public static void main(String[] args) {
      //  1. Post-Increment / Post-Decrement

        int a = 5;
        int b = a++;  // b = 5, a = 6 (original value used first, then incremented)
       // The original value is used first, then incremented.


//        2. Pre-Increment / Pre-Decrement
        int a1 = 5;
        int b1 = ++a;  // a = 6, b = 6 (incremented first, then used)
  //      The value is incremented first, then used.


    }
}
