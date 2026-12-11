package basics;

/**
 * Lambda expressions: a lambda implements a functional interface's single method inline.
 * Two interfaces are shown - {@code demo} (returns a String) and {@code demovoid} (void) -
 * each implemented as a lambda. Run the main method to see the lambda bodies execute.
 */
public class R21_Lambda {

    public static void main(String[] args) {
        demo d=a-> "Welcome "+a; // lambda: single parameter `a` returns a String
        System.out.println(d.run("Sumit")); //Welcome Sumit

        demovoid d2=a-> System.out.println(a); // void lambda: body is a statement
        d2.run("this is void function with sout"); //this is void function with sout


    }

    @FunctionalInterface
    interface demo{
        String run(String str);
    }


    @FunctionalInterface
    interface demovoid{
        void run(String str);
    }
}
