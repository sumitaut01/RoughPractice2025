package basics.javapgms;

import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Highest-occurring character in a string.
 *
 * <p>Count characters in a TreeMap (alphabetical order), then keep the entry
 * with the largest count. On a tie the alphabetically first character wins
 * because of the TreeMap ordering. NOTE: {@link #Rough()} is unfinished.
 */
public class R_XHighetOccuringChar {

    public static void main(String[] args) {

        String str="aaaaxxxxccdddvvvvvvvv";
        TreeMap<Character,Integer> tm=new TreeMap<Character,Integer>();

        for(Character ch:str.toCharArray()){
            tm.put(ch,tm.getOrDefault(ch,0)+1 );
        }
        int count=0;
        Character ch=null;
        for(Map.Entry<Character,Integer> en:tm.entrySet()){

            if(en.getValue()>count){
                count=en.getValue();
                ch=en.getKey();
            }
        }

        System.out.println(ch+"  "+ count);//v 8

    }

    @Test
    public void Rough(){
        String str="aaaaxxxxccdddvvvvvvvv";

        LinkedHashMap<Character,Integer> lhm=new LinkedHashMap<>();
        int max=0;
        int currMax=0;
        for(Character c:str.toCharArray()){
            lhm.put(c,lhm.getOrDefault(c, 0)+1);
        }

    }
}
