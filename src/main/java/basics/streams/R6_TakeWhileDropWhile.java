package basics.streams;

import java.util.ArrayList;
import java.util.List;

/**
 * Java 9 {@code takeWhile}: keeps taking elements while the predicate is true and stops
 * at the FIRST failure - it does not filter the rest. For [12,5,4,11,6,88] and x&gt;10
 * only 12 is printed (5 breaks the run). {@code dropWhile} is the mirror image.
 */
public class R6_TakeWhileDropWhile {

    public static void main(String[] args) {

        List<Integer> lst=List.of(12,5,4,11,6,88);
        lst.stream().takeWhile(x->x>10).forEach(System.out::println);//12
        //notice that its stops at first faiure
    }
}
