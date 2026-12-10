package basics.collections;

import java.util.ArrayList;
import java.util.List;

/**
 * Removing elements while iterating *safely*: {@link java.util.Collection#removeIf}
 * uses the collection's own iterator and is the preferred one-liner.
 *
 * <p>The file name mentions fail-safe iterators; the commented placeholders point at
 * the two other safe styles: {@code Iterator.remove()} and
 * {@code stream().filter(...)}.
 */
public class FailSafeIterators {

    public static void main(String[] args) {

        // removeif

        List<String> names=new ArrayList<>();

        names.add("Sumit");
        names.add("Amit");
        names.add("Neha");
        System.out.println(names);//[Sumit, Amit, Neha]

        names.removeIf(s->s.contains("u"));
        System.out.println(names);//[Amit, Neha]

        //2 Iterator.remove

        // stream filter

    }
}
