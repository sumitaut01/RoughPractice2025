package basics.lambdaexpressions;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Lambda theory in code: contrast an anonymous-class implementation with the lambda
 * equivalent (the concise {@code () -> ...} form added in Java 8), then exercise Consumer,
 * Supplier, Predicate and Function. NOTE: the {@code @FunctionalInterface} interface
 * {@code i1} is declared inside main and the local variable shadows the type name - legal
 * but confusing in a real codebase.
 */
public class Theory {

    //Why lambdas were added
    //Before Java 8, you had to write anonymous classes:
    //
    //Runnable r = new Runnable() {
    //    public void run() {
    //        System.out.println("Running");
    //    }
    //};

    //With a lambda:
    //Runnable r = () -> System.out.println("Running");
    //
    //Much cleaner and readable.
    public static void main(String[] args) {
        //Without Lambda
        @FunctionalInterface
        interface i1 {
            void demo();
        }
        i1 i1 = new i1() {
            @Override
            public void demo() {
                System.out.println("test");
            }
        };
        i1.demo();//test

        //With Lambda
       i1 ii = () -> System.out.println("something");
        ii.demo();

        //consumer
        Consumer<String> con= string-> System.out.println(string);
        con.accept("love");//love

        //supplier
        Supplier<String> st=()-> "Sumit";
        System.out.println(st.get());//Sumit

        //predicate
        Predicate<Integer> isRight= n->n>2;
        System.out.println(isRight.test(1));//false
        System.out.println(isRight.test(4));//true

        //function
        Function<String,Integer> func= string->string.length();
        System.out.println(func.apply("sagar"));

        //bifunction

    }
}
