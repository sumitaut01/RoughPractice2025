package basics.map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap basics: {@code put} returns the previous value (null when the key is new),
 * and containsKey/containsValue/get are shown.
 *
 * <p>NOTE: the trailing comments on the first two puts are wrong - {@code put} returns
 * the previous value ("sumit"), not the new one; the value is lowercase "sumit", so
 * containsValue("sumit") is false only because it was later replaced by "sumitNew".
 */
public class HashMapDemo {

    public static void main(String[] args) {

        Map<String, String> hm = new HashMap<>();

        System.out.println(hm.put("name", "sumit"));//null
        System.out.println(hm.put("name", "sumit"));//sumit
        System.out.println(hm.put("name", "sumitNew"));//sumit

        System.out.println(hm.containsValue("xx"));//false
        System.out.println(hm.containsValue("sumit"));//false
        System.out.println(hm.containsValue("sumitNew"));//true

        System.out.println(hm.containsKey("xx"));//false
        System.out.println(hm.containsKey("name"));//true

        System.out.println(hm.get("nonExiting"));//null

        System.out.println(hm.getOrDefault("college", "kits"));
        System.out.println(hm);//
        // note it won't add college key in original hashmap

    }
}
