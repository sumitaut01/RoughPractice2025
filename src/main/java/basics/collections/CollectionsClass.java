package basics.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * The {@link Collections} utility class vs. the {@link Collection} interface:
 * {@code Collections} provides static helpers (sort, reverse, synchronized*),
 * while {@code Collection} is the root interface of the collections framework.
 *
 * <p>NOTE: {@code Collections.synchronizedCollection(alist)} returns a wrapped view
 * that is ignored here - the local list stays unsynchronized. Assign the result to
 * use the wrapper.
 */
public class CollectionsClass {

    public static void main(String[] args) {

        List<String> alist=new ArrayList<>();

        alist.add("afirst");//true
        alist.add("bsecond");//true
        alist.add("bnth");//true

        System.out.println(alist);//[afirst, bsecond, bnth]
//Collections is a utility class
        //Collection is interface
        //1
        Collections.reverse(alist);
        System.out.println(alist);//[bnth, bsecond, afirst]

        //
        Collections.sort(alist);
        System.out.println(alist);//[afirst, bnth, bsecond]

        //
        // Returns a synchronized view; must be assigned to be used (see class note).
        Collections.synchronizedCollection(alist);
        /*
        Returns a synchronized (thread-safe) collection backed by the specified collection. In order to guarantee serial access, it is critical that all access to the backing collection is accomplished through the returned collection.
         */

        System.out.println("------Using Sorting----");
        Collections.sort(alist);
        System.out.println(alist);
        alist.sort(Collections.reverseOrder());
        System.out.println(alist);

        //[afirst, bnth, bsecond]
        //[bsecond, bnth, afirst]
    }

}
