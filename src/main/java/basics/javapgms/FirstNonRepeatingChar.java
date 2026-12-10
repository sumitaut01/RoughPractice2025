package basics.javapgms;

import org.testng.annotations.Test;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * First non-repeating character in a string.
 *
 * <p>A LinkedHashMap counts occurrences while keeping insertion order, so the
 * first key with count 1 is the answer. Three implementations are kept as
 * practice; all return 'd' for "aabbcdefcac".
 */
public class FirstNonRepeatingChar {

    public static void main(String[] args) {

        String str="aabbcdefcac";  // o/p d1

        // Count every character, preserving first-seen order.
        LinkedHashMap<Character,Integer> hm=new LinkedHashMap<>();
        for(Character ch: str.toCharArray()){
           hm.put(ch,hm.getOrDefault(ch,0)+1);
        }

        System.out.println(hm);//{a=3, b=2, c=3, d=1, e=1, f=1}

        // Walk in insertion order and stop at the first count of 1.
        for(Character c: hm.keySet()){
           if(hm.get(c)==1){
               System.out.println(c+" "+hm.get(c));//d 1
               break;
           }
        }
    }

    /** Alternative using Map.Entry instead of a key lookup. */
    @Test
    public void Rough(){
        String str="aabbcdefcac";  // o/p d1

        LinkedHashMap<Character,Integer> lhm=new LinkedHashMap<>();
        for ( Character c:str.toCharArray()){
            lhm.put(c, lhm.getOrDefault(c,0)+1);
        }

        for(Map.Entry<Character,Integer> e: lhm.entrySet()){
            if(e.getValue()==1){
                System.out.println(e);
                break;
            }
        }
    }

    /** Alternative that counts by index and walks the keys with an Iterator. */
    @Test
    public void Rough2(){
        String str="aabbcdefcac";  // o/p d1

        LinkedHashMap<Character,Integer> lhm=new LinkedHashMap<>();

        for(int i=0;i<str.length();i++){
            lhm.put(str.charAt(i),(lhm.getOrDefault(str.charAt(i), 0))+1);
        }

        Iterator<Character> it=lhm.keySet().iterator();

        while(it.hasNext()){
            Character ch=it.next();
            if(lhm.get(ch)==1) {
                System.out.println(ch);
                break;
            }
        }
    }
}
