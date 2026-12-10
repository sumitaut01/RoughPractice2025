package basics.javapgms;

import org.testng.annotations.Test;

import java.util.HashMap;

/**
 * Two Sum variants: find pairs in an array that add up to a target.
 *
 * <p>The efficient approach stores each value in a HashMap while scanning, then
 * checks whether its complement (target - current) has already been seen.
 * Several versions are kept here because this is a practice file.
 */
public class R2_TwoSum {

    //print sum of pairs who add upto 9
    public static void main(String[] args) {

        int[] a = {0, 9, 2, 3, 4, 5, 6, 7, 8, 1};
        int eSum = 9;
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            int expected = eSum - a[i];
            // NOTE: a[expected] looks up another array element. The intended
            // check is hm.containsKey(expected).
            if (hm.containsKey(a[expected])) {
                System.out.println(a[i] + " " + expected);
            }
            hm.put(a[i], i);
        }
    }

    /** Same idea but prints the indexes of each matching pair. */
    @Test
    public void twosumwithindexes() {

        int[] a = {0, 9, 2, 3, 4, 5, 6, 7, 8, 1};
        int eSum = 9;

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            int desired = eSum - a[i];
            boolean bfound = false;
            if (hm.containsKey(desired)) {
                bfound = true;

            }
            hm.put(a[i], i);
            if (bfound) {
                System.out.println("found pair " + a[i] + " " + desired + "at indices " + i + " & " + hm.get(desired));
            }
        }

//        found pair 9 0at indices 1 & 0
//        found pair 5 4at indices 5 & 4
//        found pair 6 3at indices 6 & 3
//        found pair 7 2at indices 7 & 2
//        found pair 1 8at indices 9 & 8
    }

    /** Compact variant: prints the pair values, no index tracking. */
    @Test
    public void Rough() {

        int[] a = {0, 9, 2, 3, 4, 5, 6, 7, 8, 1};
        int eSum = 9;

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            int desired = eSum - a[i];

            if (hm.containsKey(desired)) {
                System.out.println(desired + " " + a[i]);
            } else {
                hm.put(a[i], i);
            }

        }

    }

    /** Standard two-sum implementation; only stores values not yet seen. */
    @Test
    public void TwoSum() {

        int[] a = {0, 9, 2, 3, 4, 5, 6, 7, 8, 1};
        int eSum = 9;

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < a.length; i++) {

            int diff = eSum - a[i];
            if (hm.containsKey(diff)) {
                System.out.println("pair is " + a[i] + " " + diff);
            }
            else{
                hm.put(a[i],i);
            }
        }
    }

    /** Shortest version - the same logic as TwoSum above. */
    @Test
    public void Rough120826(){
        int[] a = {0, 9, 2, 3, 4, 5, 6, 7, 8, 1};
        int eSum = 9;

        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int i=0;i<a.length;i++){
            if(hm.containsKey(eSum-a[i])){
                System.out.println(a[i] +" "+(eSum-a[i]));
            }
            else{
                hm.put(a[i],i);
            }
        }
    }
}
