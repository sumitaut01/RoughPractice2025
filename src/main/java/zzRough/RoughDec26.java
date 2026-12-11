package zzRough;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * Three ways to loop a HashMap (entrySet, keySet, forEach) and a character-frequency
 * counter built with HashMap<Character, Integer>. No main method - run the @Test methods.
 */
public class RoughDec26 {

    @Test
    public void HashMap_1() {
        HashMap<String, String> hm = new HashMap<>();

        hm.put("name", "sumit");
        hm.put("lastname", "raut");
        hm.put("college", "kits");

        //1
        for (Map.Entry<String, String> es : hm.entrySet()) {
            System.out.println(es.getKey() + " " + es.getValue());
        }


        //2
        System.out.println("way 2");
        for (String s : hm.keySet()) {
            System.out.println(hm.get(s));
        }

//3
        System.out.println("way 3");
        hm.forEach((k, v) -> System.out.println(hm.get(k)));

    }

    @Test
    public void HashMap_Char_Occur() {
        String str = "This is it";

        HashMap<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            if (hm.containsKey(str.charAt(i))) {
                hm.put(str.charAt(i), hm.get(str.charAt(i) + 1));
            } else {
                hm.put(str.charAt(i), 1);
            }
        }


    }
}
