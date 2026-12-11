package basics;

import java.util.HashMap;
import java.util.Map;

/**
 * {@code Map} basics with {@link java.util.HashMap}. Shows that {@code put} returns the
 * previous value (null on first insert, then the old value on overwrite), plus
 * {@code get}, {@code containsKey}, {@code getOrDefault} (returns a fallback but does NOT
 * insert it) and {@code containsValue}. Run the main method to see the outputs.
 */
public class R23_MapInterface {

    public static void main(String[] args) {
        Map<String,Integer> hm=new HashMap<>();
        System.out.println(hm.put("Sumit",35));//null if value added first time for the key
        System.out.println(hm.put("Sumit",36));//35 old value
        hm.put("Amit",40);
        hm.put("neha",31);


        System.out.println(hm.get("Sumit"));//35
        System.out.println(hm.containsKey("Sumit"));//true
        System.out.println(hm.getOrDefault("NewKey", 99));// key absent, so returns fallback 99 (does not add the key)
        System.out.println(hm.getOrDefault("NewKey", 98));// still absent, so returns fallback 98

        System.out.println(hm.containsValue("nonexisting"));//false
        System.out.println(hm.containsValue(36));//true



    }
}
