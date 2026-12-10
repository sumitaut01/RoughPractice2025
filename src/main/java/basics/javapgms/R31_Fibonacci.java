package basics.javapgms;

import org.testng.annotations.Test;

/**
 * Fibonacci sequences - three variants of the same iterative idea.
 *
 * <p>Print the first two terms, then repeatedly add the previous two.
 * NOTE: {@link #rough()} has a bug: {@code b = c; a = b;} makes a equal to the
 * new b, so the sequence repeats instead of advancing.
 */
public class R31_Fibonacci {

    public static void main(String[] args) {

        // 0 1 1 2 3 5

        int first=0;
        int second=1;

        System.out.print(first+" ");
        System.out.print(second+" ");

        for(int i=0;i<=3;i++){
            int c=first+second;
            System.out.print(c+" ");
            first=second;
            second=c;
        }
//0 1 1 2 3 5
    }

    @Test
    public void rough(){

        int a=0,b=1;
        System.out.print(a+" ");
        System.out.print(b+" ");
        for(int i=0;i<5;i++ ){

            int c=a+b;
            System.out.println(" "+c);
            // BUG: a must be set to the OLD b before b changes (see Rough() below).
            b=c;
            a=b;

        }
    }

    @Test
    public void Rough(){
        // 0 1 1 2 3 5

        int a=0;
        int b=1;

        System.out.print(a +" "+b);
        int c;
        for(int i=0;i<5;i++){
           c=a+b;
            System.out.print(" "+c);
           a=b;
           b=c;
        }

    }

    public void Rough2() {

        int first = 0;
        int second = 1;
        System.out.println(first + " " + second);

    }
}
