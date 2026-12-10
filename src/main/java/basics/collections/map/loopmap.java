package basics.collections.map;

import java.util.HashMap;
import java.util.Map;

/**
 * Map iteration demo.
 *
 * <p>{@code main} only creates a map and prints it, so the entrySet() comment
 * on line 20 is stale (all three entries are actually printed). The long
 * comment below the class lists the six common ways to loop over a Map.
 */
public class loopmap {
    public static void main(String[] args) {

        HashMap<String, String> hm = new HashMap<>();
        System.out.println(hm.entrySet());//[]
        hm.put("name", "sumit");
        hm.put("lastname", "raut");
        hm.put("college", "kits");

        // NOTE: this comment is stale - all three entries are printed.
        System.out.println(hm.entrySet());//[name=sumit, lastname=raut, college=kits]
        System.out.println(hm);//{name=sumit, lastname=raut, college=kits}

    }

}

//Suppose You Have:
//Map<String, Integer> map = new HashMap<>();
//map.put("Apple", 10);
//map.put("Banana", 20);
//map.put("Mango", 30);
//✅ 1. Loop through Keys Only
//for (String key : map.keySet()) {
//    System.out.println("Key: " + key);
//}
//map.keySet() returns a Set<K> of keys.
//
//✅ 2. Loop through Values Only
//java
//Copy
//Edit
//for (Integer value : map.values()) {
//    System.out.println("Value: " + value);
//}
//map.values() returns a Collection<V> of all values.
//
//✅ 3. Loop through Key–Value Pairs (Entry Set)
//java
//Copy
//Edit
//for (Map.Entry<String, Integer> entry : map.entrySet()) {
//    System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
//}
//Most common and efficient method.
//
//✅ 4. Using Lambda + forEach()
//map.forEach((key, value) -> System.out.println(key + " => " + value));
//Short and clean. Great for functional style.
//✅ 5. Using Iterator (when you need to remove entries)

//Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
//while (iterator.hasNext()) {
//    Map.Entry<String, Integer> entry = iterator.next();
//    System.out.println(entry.getKey() + " = " + entry.getValue());
//
//    // Safe removal during iteration
//    if (entry.getKey().equals("Banana")) {
//        iterator.remove();
//    }
//}
//✅ 6. Java 8 Streams
//map.entrySet()
//   .stream()
//   .filter(e -> e.getValue() > 10)
//   .forEach(e -> System.out.println(e.getKey() + ": " + e.getValue()));
//Useful for filtering, sorting, mapping, etc.
//
//📦 Summary Table
//Loop Type	Access	Code Snippet
//Keys	Only keys	for (K key : map.keySet())
//Values	Only values	for (V val : map.values())
//Key-Value	Both	for (Map.Entry<K,V> e : map.entrySet())
//Lambda	Both	map.forEach((k,v) -> {...})
//Iterator	Both + delete	Iterator<Map.Entry<K,V>>
//Stream API	Both + filter	map.entrySet().stream()...
