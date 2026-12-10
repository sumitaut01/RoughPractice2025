package basics.collections.advancedcollections;

import java.util.Iterator;

/**
 * {@link java.util.concurrent.CopyOnWriteArrayList}: every write copies the backing
 * array, so iterators work on a snapshot and never throw
 * ConcurrentModificationException.
 *
 * <p>That is why adding to the list inside the while-loop below is safe: the active
 * iterator only sees the original [1,2,3,4], while the list grows to [1..8].
 * (Note the class name shadows {@code java.util.concurrent.CopyOnWriteArrayList},
 * so the fully-qualified name is used for the field.)
 */
public class CopyOnWriteArrayList {

    public static void main(String[] args) {

        java.util.concurrent.CopyOnWriteArrayList<Integer> lst=new java.util.concurrent.CopyOnWriteArrayList<Integer>();

        System.out.println("Before Adding Data ");
        System.out.println(lst);//[]
        lst.add(1);
        lst.add(2);
        lst.add(3);
        lst.add(4);
        System.out.println("After Adding Data ");
        System.out.println(lst);//[1, 2, 3, 4]

        Iterator<Integer> lsyIt=lst.iterator();
        while(lsyIt.hasNext()){
            System.out.println(lsyIt.next());
        }
        System.out.println("After Adding Data ");
        System.out.println(lst);

        //changing while iterating
        System.out.println("Before Changing");
        System.out.println(lst);
        //Before Changing
        //[1, 2, 3, 4]
        Iterator<Integer> lsyIt2=lst.iterator();
        while(lsyIt2.hasNext()){
            System.out.println(lsyIt2.next());
            lst.add(lst.size()+1);
        }

        System.out.println("After Changing");
        System.out.println(lst);
        //After Changing
        //[1, 2, 3, 4, 5, 6, 7, 8]
    }

}
