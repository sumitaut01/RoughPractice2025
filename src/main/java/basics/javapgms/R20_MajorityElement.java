package basics.javapgms;
import java.util.HashMap;

/**
 * Majority element: the value that appears more than n/2 times.
 *
 * <p>Count occurrences in a HashMap, then look for a count above n/2.
 * O(n) time, O(n) space. (Boyer-Moore voting would do it in O(1) space.)
 */
public class R20_MajorityElement {
    public static void main(String[] args) {

        Integer[] arr = {2, 2, 1, 2, 3, 2, 2};

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int num : arr) {
            // getOrDefault keeps the counting idiom short (no null check).
            hm.put(num, hm.getOrDefault(num, 0) + 1);
        }

        int majorityCount = arr.length / 2;
        boolean found = false;

        for (var entry : hm.entrySet()) {
            if (entry.getValue() > majorityCount) {
                System.out.println("Majority Element: " + entry.getKey());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Majority Element");
        }
    }
}
