package basics.javapgms;

import org.testng.annotations.Test;

/**
 * Maximum sum of any subarray of size k (fixed-size sliding window).
 *
 * <p>Compute the first window's sum, then slide it: add the new element and
 * subtract the element that left the window. This keeps it O(n).
 */
public class R16_MaximumSumofSubarrayOfSizeK {

    public static void main(String[] args) {

        //Given an array of integers and a number k, find the maximum sum of a subarray of size k.
        //arr = [2, 1, 5, 1, 3, 2], k = 3
        //Explanation: Subarray [5, 1, 3] has the maximum sum = 9

        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int windSum = 0;
        int maxSum = 0;

        // Sum of the first window: 2 + 1 + 5 = 8.
        for(int i=0;i<k;i++){
            windSum+=arr[i];//8
        }

        // Slide one position at a time: add arr[j], drop arr[j-k].
        for(int j=k;j<arr.length;j++){
            windSum+=arr[j]-arr[j-k];
            maxSum=Math.max(windSum,maxSum);
        }
        System.out.println(maxSum);
    }

    /** Brute-force comparison: sum every window explicitly. */
    public class MaxSubarrayBruteForce {

        public static void bruteForce(int[] arr) {
            int part = 3; // size of the subarray
            int maxsum = Integer.MIN_VALUE;
            int currSum;

            //length 6
            //
            for (int i = 0; i <= arr.length - part; i++) {
                currSum = 0;
                for (int j = i; j < i + part; j++) {
                    currSum += arr[j];
                }
                System.out.println("Subarray starting at index " + i + ": Sum = " + currSum);
                if (currSum > maxsum) {
                    maxsum = currSum;
                }
            }

            System.out.println("Max Sum of subarray of size " + part + " = " + maxsum);
        }

        public static void main(String[] args) {
            int[] arr = {2, 1, 5, 1, 3, 2};
            bruteForce(arr);
        }
    }

    /** Practice version of the brute force (uses an explicit j loop). */
    @Test
    public void Rough(){

        int[] arr = {2, 1, 5, 1, 3, 2};
        int K=3;
        int maxsum=0;
        int curSum=0;

        for(int i=0;i<=K;i++){
            curSum=0;
            for(int j=i;j<i+3;j++){
                curSum=curSum+arr[j];
            }
            System.out.println(curSum);
            if (curSum>maxsum){
                maxsum=curSum;
            }

        }
        System.out.println(maxsum);

    }

}
