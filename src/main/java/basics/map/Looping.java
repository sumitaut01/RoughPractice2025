package basics.map;

import java.util.Map;

/**
 * Iterating a {@link java.util.Map}: {@code Map.of(...)} creates an immutable map with
 * unspecified iteration order, and {@code forEach((k,v) -&gt; ...)} consumes both entries.
 * The order in the comment is illustrative, not guaranteed.
 */
public class Looping {

    public static void main(String[] args) {

        Map.of("name", "sumit", "college", "kits", "location", "bhandara")
                .forEach((k, v) -> System.out.println(k + " " + v));
        //location bhandara
        //name sumit
        //college kits
    }
}
