package basics.functionalinterface;

import java.util.function.Consumer;

/**
 * {@link Consumer}: one input, no return - {@code accept()} performs a side effect
 * (here printing the upper-cased value).
 */
public class R3_ConsumerInterface {
    public static void main(String[] args) {

        Consumer<String> con=s-> System.out.println(s.toUpperCase());
        con.accept("this in lowercase");//THIS IN LOWERCASE
    }
}
