package basics.functionalinterface;

import java.util.function.Supplier;

//        Supplier<T>	T get()	Returns value, takes nothing
/**
 * {@link Supplier}: no input, one output - {@code get()} supplies a value lazily.
 * Useful for lazy defaults and factories.
 */
public class R2_SupplierInterface {

    public static void main(String[] args) {
        Supplier<String> str=()-> "this from supplier";
        System.out.println(str.get());//this from supplier

    }

}
