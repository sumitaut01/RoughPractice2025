package basics.javapgms.citi_preparation.pgms

import org.testng.annotations.Test

import java.util.stream.Collectors
import java.util.stream.Stream

/**
 * Java Streams demo (written in Groovy): {@code filter} keeps only names starting
 * with "S", {@code map} transforms each element, and {@code collect} turns the
 * result into a List. Run the {@code first} test via TestNG.
 *
 * <p>Key lesson shown in the comments: a stream is single-use - after a terminal
 * operation like collect(), reusing it throws IllegalStateException.
 */
class R2_Streams {

    @Test
    public void first(){


        Stream<String> st=List.of("Sumit","Neha","Hitesh","Amit").stream();
        System.out.println(st.filter(s->s.startsWith("S")).collect(Collectors.toList()));//[Sumit]

        //Remember , after the terminal operation, stream cant be used again
        //System.out.println(st.map(s->s+"=>"+s.length()).collect(Collectors.toList()));
        //will throw below error
        //java.lang.IllegalStateException: stream has already been operated upon or closed

        Stream<String> st2=List.of("Sumit","Neha","Hitesh","Amit").stream();
        System.out.println(st2.map(s->s+"=>"+s.length()).collect(Collectors.toList()));
        //[Sumit=>5, Neha=>4, Hitesh=>6, Amit=>4]







    }
}
