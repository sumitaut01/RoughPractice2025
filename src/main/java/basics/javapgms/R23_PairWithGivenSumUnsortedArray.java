package basics.javapgms;

import java.util.HashSet;

/**
 * Find a pair in an unsorted array whose sum equals a target (here 5+... = 6).
 *
 * <p>Idea: keep seen values in a HashSet; for each value check whether its
 * complement (target - value) is already present.
 *
 * <p>NOTE: the print uses {@code arr[i]}, but {@code i} is the element VALUE,
 * not an index. It happens to work for this input by coincidence and will throw
 * ArrayIndexOutOfBoundsException for most others. Print {@code i} and
 * {@code 6 - i} instead.
 */
public class R23_PairWithGivenSumUnsortedArray {

    public static void main(String[] args) {

    Integer [] arr={8,3,4,2,5};

        Integer sum=6;

        HashSet<Integer> hs=new HashSet<>();
        for(int i: arr) {
            if (hs.contains(6-i)){
                // BUG: arr[i] indexes by value - see the class note.
                System.out.println( arr[i]+ " "+ (6-arr[i]));
                break;
            }
            else{
                hs.add(i);
            }
        }

        }

}
