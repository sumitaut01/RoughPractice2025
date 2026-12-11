package basics.collections.map;

import java.util.HashMap;
import java.util.LinkedHashMap;

/**
 * LinkedHashMap demo: a Map that remembers insertion order through an internal
 * doubly-linked list. Run {@code main} to see entries print in the exact order
 * they were added - a plain HashMap gives no such guarantee.
 */
public class LinkedHashMapDemo {

    public static void main(String[] args) {

        // The declared type is HashMap, but the actual object is a LinkedHashMap,
        // so insertion order is preserved (a plain HashMap would not guarantee it).

        HashMap<String, String> lhm = new LinkedHashMap<>();
        lhm.put("name","sumit");
        lhm.put("city","bhandara");
        lhm.put("course","it");
        System.out.println(lhm);//{name=sumit, city=bhandara, course=it}
    }
}
