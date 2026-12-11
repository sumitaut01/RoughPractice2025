package basics.functionalinterface;

/**
 * A functional interface has exactly one abstract method, so a lambda can implement it.
 * {@link run} qualifies implicitly; {@link runAgain} is annotated
 * {@code @FunctionalInterface} (a second abstract method would fail to compile).
 * Static and default methods are allowed and do not count toward the single abstract
 * method.
 */
public class R1_functionalInterface {

    public static void main(String[] args) {
        run r1=()-> System.out.println("I am running");
        r1.demo();//I am running

        runAgain.staticMethod(); //static method is accessible directly
        //static allowed

    }

    //functional interface can only have one abstract methods
    /** Minimal functional interface (one abstract method) implemented by a lambda. */
    interface run{
        void demo();
    }

    /** Marked {@code @FunctionalInterface}: static and default methods are allowed. */
    @FunctionalInterface
    interface runAgain{
        void demo1();
        //void demo2();// cant have second abstract method inside @FunctionalInterface

        public static void staticMethod(){
            System.out.println("static allowed");
        }

        //default method
        public default void defaultMethod(){
            System.out.println("default allowed");
        }
    }

}
