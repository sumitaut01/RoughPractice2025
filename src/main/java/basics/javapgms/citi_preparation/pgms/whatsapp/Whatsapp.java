package basics.javapgms.citi_preparation.pgms.whatsapp;

import org.testng.annotations.Test;

import java.util.LinkedHashMap;

/**
 * First non-repeated character using a LinkedHashMap (insertion order kept), then
 * a stream {@code filter(value == 1).findFirst()}.
 *
 * <p>{@code printStackTrace} is not used; the result prints the whole entry (e.g.
 * {@code f=1}). NOTE: spaces are not excluded, so a space can win if present.
 */
public class Whatsapp {
    @Test
    public void demo_1(){

        //write a java program to find first non repeated character with one for loop and
        //without disturbing the space

        String str="software";
        // LinkedHashMap keeps insertion order, which lets us report the FIRST
        // non-repeated character after counting.
        LinkedHashMap<Character,Integer> lhm=new LinkedHashMap<>();
        // Count how many times each character appears in the string.
        for(Character c:str.toCharArray()){
            if(!lhm.containsKey(c)){
               lhm.put(c,1);
            }
            else{
                lhm.put(c, lhm.get(c)+1);
            }
        }
        // Keep entries that appear exactly once, then take the first one
        // (insertion order makes it the first non-repeated character).
        System.out.println(lhm.entrySet().stream().filter(entry->entry.getValue()==1).findFirst().orElse(null));
    }

}
