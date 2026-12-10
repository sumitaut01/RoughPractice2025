package basics.javapgms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Convert a List of names into a Map name -> name-length using streams.
 *
 * <p>{@code Collectors.toMap(keyMapper, valueMapper)}. NOTE: duplicate keys throw
 * IllegalStateException unless a merge function is supplied.
 */
public class ListToMap {

    public static void main(String[] args) {

        List<String> names=new ArrayList<>();

        names.add("Sumit");
        names.add("Neha");
        names.add("Pooja");
        names.add("Raghav");
        System.out.println(names.stream().collect(Collectors.toMap( s->s,s->s.length())));
        //{Raghav=6, Neha=4, Pooja=5, Sumit=5}

    }
}
