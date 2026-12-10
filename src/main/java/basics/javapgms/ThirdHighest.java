package basics.javapgms;

/**
 * Third highest DISTINCT value in an array.
 *
 * <p>Track the top three in one pass; duplicate values are skipped with the
 * {@code x != first/second} guards. Returns null when there is no third value.
 * {@code long} sentinels avoid confusion with {@code Integer.MIN_VALUE} inputs.
 */
public class ThirdHighest {
    public static Integer getThirdHighest(int[] nums) {
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int x : nums) {
            // Push the top-three window down when a new maximum arrives.
            if (x > first) {
                third = second;
                second = first;
                first = x;
            } else if (x > second && x != first) {
                third = second;
                second = x;
            } else if (x > third && x != first && x != second) {
                third = x;
            }
        }

        return (third == Long.MIN_VALUE) ? null : (int) third;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 30, 25};
        System.out.println("3rd Highest: " + getThirdHighest(arr)); // Output: 20
    }
}
