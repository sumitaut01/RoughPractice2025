package basics.javapgms;

import java.util.HashSet;

/**
 * Intersection of two unsorted arrays using a HashSet.
 *
 * <p>Put the second array into a set, then print every first-array value that is
 * present. O(n+m) average time, O(m) space.
 */
public class R21_IntersectionUnsoredArray {
    public static void main(String[] args) {

        Integer []arr1 ={10,20,30,40};
        Integer []arr2={10,50,40};

        HashSet<Integer> hs=new HashSet<>();

        for(Integer i:arr2){
            hs.add(i);
        }

        for(Integer i:arr1){
            // contains() is O(1) on a HashSet.
            if(hs.contains(i)) {
                System.out.println(i);
            }
        }

    }
}
