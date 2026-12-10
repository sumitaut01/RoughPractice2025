package basics.recursion;

/**
 * Baseline before recursion: a plain chain of method calls main -&gt; print1 -&gt; print2 -&gt;
 * print3 -&gt; print4. Each method calls the next, which is the same call-stack shape
 * recursion produces - just without the self-call or base case.
 */
public class R1_SimpleFuncionCalls {

    public static void main(String[] args) {

        System.out.println("Inside main");
        print1();
    }
    static void print1(){
        System.out.println(1);
        print2();
    }
    static void print2(){
        System.out.println(2);
        print3();
    }
    static void print3(){
        System.out.println(3);
        print4();
    }
    static void print4(){
        System.out.println(4);
    }

}
