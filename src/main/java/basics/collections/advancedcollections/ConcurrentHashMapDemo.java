package basics.collections.advancedcollections;

import java.util.concurrent.ConcurrentHashMap;

/**
 * {@link java.util.concurrent.ConcurrentHashMap}: unlike HashMap it can be read and
 * written concurrently, and iteration is weakly consistent (no
 * ConcurrentModificationException).
 *
 * <p>NOTE: it does NOT allow null keys or values - the commented {@code put(null,
 * null)} throws NullPointerException.
 */
public class ConcurrentHashMapDemo {

    public static void main(String[] args) {
// we can crud while iterating which is not allowed in other ds

        ConcurrentHashMap<String,String> cm=new ConcurrentHashMap<>();
        cm.put("name", "sumit");
        cm.put("degree", "be");
        //cm.put(null,null);//Exception in thread "main" java.lang.NullPointerException
       // cm.entrySet();
       // cm.keys();
    }
}
