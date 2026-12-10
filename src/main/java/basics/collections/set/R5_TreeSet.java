package basics.collections.set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

//What	is	a	TreeSet?	How	is	different	from	a	HashSet?
//TreeSet	implements	Set,	SortedSet	and	NavigableSet	interfaces.
// TreeSet	is	similar	to	HashSet	except	that
//it	stores	element’s	in	Sorted	Order.

/**
 * TreeSet ordering demo.
 *
 * <p>Elements are kept sorted by natural order. {@code descendingSet()} returns
 * a reversed VIEW (it does not change the original); copying to an ArrayList and
 * calling Collections.reverse() produces a separate reversed list.
 */
public class R5_TreeSet {
    public static void main(String[] args) {
        TreeSet<String> treeSet=new TreeSet<>();
        treeSet.add("A");
        treeSet.add("Z");
        treeSet.add("S");
        treeSet.add("D");
        System.out.println(treeSet);//[A, D, S, Z]

        //1
        // A live reversed view; the underlying TreeSet stays ascending.
        System.out.println(treeSet.descendingSet());//[Z, S, D, A]
        System.out.println(treeSet);//[A, D, S, Z]

        // Independent copy, then reverse it in place.
        ArrayList<String> rev=new ArrayList<>(treeSet);
        Collections.reverse(rev);
        System.out.println(rev);//[Z, S, D, A]

    }

}
