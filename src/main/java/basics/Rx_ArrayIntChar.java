package basics;

/**
 * Array storage rules: an {@code Object[]} can hold any reference type (here a String),
 * while an {@code int[]} holds primitive ints and also accepts a {@code char} (auto-widened
 * to its int value). Run the main method to inspect the arrays.
 */
public class Rx_ArrayIntChar {


    public static void main(String[] args) {
        Object[] arr=new Object[4]; // Object[] accepts any reference type
        arr[0]=new String("sumit");


        //integer and below allowed
        int [] arr2=new int[4]; // primitive int array
        arr2[0]='c'; // char widens to its int code
        arr2[1]=1;







    }
}
