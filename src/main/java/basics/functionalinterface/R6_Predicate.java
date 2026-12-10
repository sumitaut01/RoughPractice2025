package basics.functionalinterface;

import java.util.function.Predicate;

/**
 * {@link Predicate}: one input, boolean output via {@code test}. Here it checks
 * {@code isEmpty()}, so "nonempty" returns false (the trailing comment has a typo:
 * "flase").
 */
public class R6_Predicate {

    public static void main(String[] args) {

        Predicate<String> prd=s->s.isEmpty();//true

        System.out.println(prd.test("nonempty"));//flase

    }
}
