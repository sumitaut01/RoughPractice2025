package basics.streams;

import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Advanced stream shape: collect a Set into a primitive {@code int[]} with
 * {@code mapToInt(Integer::intValue).toArray()}. (flatMap is mentioned but left as a
 * placeholder.)
 *
 * <p>NOTE: no terminal operation is called on the {@code range} calls in the original
 * draft, so those lines alone produce nothing.
 */
public class R3_streamsadvanced {

    public static void main(String[] args) {
        //1 Set to stream to array
        Set<Integer> si=new HashSet<>();
        si.add(1);
        si.add(2);
        si.add(3);
        si.add(0);
        System.out.println(si);//[0, 1, 2, 3]

        int[] uniqueArr = si.stream()
                .mapToInt(Integer::intValue)//x -> x.intValue()
                .toArray();
        System.out.println(Arrays.toString(uniqueArr));

        //flatmap

       // Stream<List<List<String>>> str=Stream.of

       // )

        //

    }

}
