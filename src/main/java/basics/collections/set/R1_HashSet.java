package basics.collections.set;

import java.util.HashSet;
import java.util.Iterator;

/**
 * HashSet example: best general-purpose Set, backed by a hash table.
 *
 * <p>Order is not guaranteed (the printed order can vary), one null element is
 * allowed, and duplicate adds are ignored. Three ways to iterate are shown.
 */
public class R1_HashSet {

    public static void main(String[] args) {

        HashSet<String> str=new HashSet<>();
        str.add("Sumit");
        str.add("Neha");
        str.add("Amit");
        // HashSet accepts one null; duplicate nulls would be ignored.
        str.add(null);
        System.out.println(str);
        //[null, Neha, Amit, Sumit]

        //2 Via Iterator
        Iterator<String> iStr=str.iterator();
        while(iStr.hasNext()){
            System.out.println(iStr.next());
        }
        //null
        //Neha
        //Amit
        //Sumit

        //3 For each
       str.forEach(s-> System.out.println(s));
        //null
        //Neha
        //Amit
        //Sumit

   // 4 For each
        System.out.println("via for loop");
        for(String s:str){
            System.out.println(s);
        }
        //via for loop
        //null
        //Neha
        //Amit
        //Sumit

    }
}
