package basics.collections.set;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/**
 * SortedSet example with TreeSet.
 *
 * <p>TreeSet keeps elements in natural order (or by a Comparator), so
 * first()/last() are meaningful and null is rejected. The second half shows a
 * custom class implementing {@link Comparable} to define its own order.
 */
public class R4_SortedSet {

    public static void main(String[] args) {

        SortedSet<String> str=new TreeSet<>();
        str.add("Sumit");
        str.add("Neha");
        str.add("Amit");
        //str.add(null);//Exception in thread "main" java.lang.NullPointerException
        System.out.println(str);//[Amit, Neha, Sumit]

        // SortedSet range access: smallest and largest elements.
        System.out.println(str.first());//Amit
        System.out.println(str.last());//Sumit
        // getFirst()/getLast() are the newer SequencedSet equivalents (Java 21+).
        System.out.println(str.getFirst());//Amit

        // TreeSet can sort custom objects if they implement Comparable.
        Stux s2=new Stux("Zebra",10);
        Stux s1=new Stux("Alpha",20);
        SortedSet<Stux> strX=new TreeSet<>();

        strX.add(s2);
        strX.add(s1);

        System.out.println(strX);//ordered by name: Alpha then Zebra

    }
}

/** Data class whose natural order is alphabetical by name. */
class Stux implements Comparable<Stux>{

String name;
int age;

    public Stux(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Stux o) {
      return this.name.compareTo(o.name);
    }
}
