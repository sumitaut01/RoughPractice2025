package basics.map;

import java.util.Comparator;
import java.util.TreeMap;

/**
 * Skeleton of a {@link java.util.TreeMap} with a Comparator. NOTE: the comparator here
 * simply mirrors natural String order (and the raw {@code new TreeMap(...)} loses
 * generics); no entries are added or printed yet. A TreeMap keeps keys sorted.
 */
public class TreeMapDemo {

    public static void main(String[] args) {

        TreeMap<String,String> tm=new TreeMap(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });

    }
}
