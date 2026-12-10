package basics.javapgms;

// add in hashmap
//add string int
//then deduct ahsmap

//listen,silent

import java.util.HashMap;

/**
 * Anagram check: two strings are anagrams when they contain the same letters
 * the same number of times.
 *
 * <p>The idea is to count characters of the first string, then decrement them
 * using the second string. NOTE: this version does not verify that all counts
 * ended at 0 (or that the lengths match), so it only prints the map for manual
 * inspection - it does not produce a boolean answer yet.
 */
public class R_28AnagramString {

    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        HashMap<Character, Integer> hm = new HashMap<>();
        for (Character c : s1.toCharArray()) {
            if (hm.containsKey(c)) {
                hm.put(c, hm.get(c) + 1);
            } else {
                hm.put(c,1);//{s=1, t=1, e=1, i=1, l=1, n=1}
            }
        }
        System.out.println(hm);
        for (Character c : s2.toCharArray()) {
            if (hm.containsKey(c)) {
                hm.put(c, hm.get(c) - 1);
            }
        }

        System.out.println(hm); // leftovers should all be 0 for an anagram
        //{s=0, t=0, e=0, i=0, l=0, n=0}

        //Rough to see equals() behaviour on hashmap
        // Two maps are equal when they contain the same key -> value pairs.

        HashMap<String,Integer> hm1=new HashMap<>();
        HashMap<String,Integer> hm2=new HashMap<>();
        HashMap<String,Integer> hm3=new HashMap<>();

        hm1.put("name",35);
        hm2.put("name",33);
        hm3.put("name",35);

        System.out.println(hm1.equals(hm2));//false
        System.out.println(hm1.equals(hm3));//true

        // multi keys
        HashMap<String,Integer> hm4=new HashMap<>();
        HashMap<String,Integer> hm5=new HashMap<>();
        HashMap<String,Integer> hm6=new HashMap<>();

        hm4.put("age",35);
        hm4.put("salary",1);

        hm5.put("age",35);

        hm6.put("age",35);
        hm6.put("salary",1);

        System.out.println(hm4.equals(hm5));
        System.out.println(hm4.equals(hm6));

    }
}
