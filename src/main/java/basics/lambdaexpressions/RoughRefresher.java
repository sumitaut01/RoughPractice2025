package basics.lambdaexpressions;

import org.apache.http.io.SessionOutputBuffer;
import org.testng.annotations.Test;

import java.util.function.*;

/**
 * Quick refresher on the four core functional interfaces: Supplier (produces a value),
 * Consumer (uses a value), Predicate (tests a value) and Function (transforms a value),
 * plus BiFunction which takes two inputs. A TestNG {@code @Test} repeats the idea inside
 * a test method.
 *
 * <p>Run {@code main(...)} for the console examples, or run {@code Rough()} as a TestNG test.
 */
public class RoughRefresher {
    public static void main(String[] args) {
        // Supplier<T>: no input, returns a value.
        Supplier<String> st=()-> "Supplies String";
        System.out.println(st.get());//Supplies String

        // Consumer<T>: takes one value, returns nothing.
        Consumer<String> cs= s-> System.out.println(s);
        cs.accept("provided string");//provided string

        // Predicate<T>: tests a value, returns a boolean.
        Predicate<String> ps= s->s.startsWith("S");

        System.out.println(ps.test("Sumit"));//true

        // Function<T,R>: maps one value to another.
        Function<String,Integer> func= s->s.length();
        System.out.println(func.apply("Sumit"));//5

        // BiFunction<T,U,R>: two inputs -> one output (String + Integer -> String).
        BiFunction<String,Integer,String> bifunc=(a,b)->a+b;
        System.out.println(bifunc.apply("Sumit", 39));

    }

    @Test
    public void Rough(){

        Supplier<String> st=()->"this is it";
        System.out.println(st.get());//this isit

    }
}
