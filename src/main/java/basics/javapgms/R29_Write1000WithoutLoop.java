package basics.javapgms;

/**
 * Print numbers without an explicit loop, using recursion instead.
 *
 * <p>{@code print(n)} prints n, n-1, ... down to 1. Note this is still a loop in
 * disguise (recursion) and will throw StackOverflowError for large n.
 */
public class R29_Write1000WithoutLoop {

    public static void main(String[] args) {

        print(5);

    }

    public  static void  print(int n){
        if(n>0){
            System.out.println("something"+n);
            print(n-1);
        }
    }

}
