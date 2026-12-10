package basics.map;

import java.util.HashMap;
import java.util.Map;

/**
 * Stream over a HashMap's keys, filtering by the associated value with
 * {@code equalsIgnoreCase}. Because a Map is not a Collection, you stream
 * {@code keySet()}/{@code values()}/{@code entrySet()} rather than the map itself.
 */
public class MapStream {

    public static void main(String[] args) {

        HashMap<String,String> data=new HashMap<>();

        data.put("name", "sumit");
        data.put("education", "BE");
        data.put("college", "Kits");

        data.keySet().stream().
                filter(k->data.get(k).equalsIgnoreCase("sumit"))
                .forEach(k-> System.out.println(k+" "+data.get(k)));
        //name sumit

    }
}
