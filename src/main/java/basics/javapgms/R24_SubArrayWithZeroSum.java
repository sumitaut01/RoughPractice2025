package basics.javapgms;

/**
 * Find subarrays whose sum is zero, printing their start/end indices.
 *
 * <p>Brute-force O(n^2): for each start, keep adding elements until the running
 * sum hits 0. NOTE: the outer {@code sum} variable is declared but never used.
 * (A prefix-sum + HashMap approach solves this in O(n).)
 */
public class R24_SubArrayWithZeroSum {

    //-3 +2 +1
    public static void main(String[] args) {

        int []arr={-5,1,2,1,1};

       // 4
        for(int i=0;i<arr.length;i++){
            int sum=Integer.MIN_VALUE; // unused - leftover from an earlier attempt
            int curr=0;
            for (int j=i;j<arr.length;j++){

                curr=curr+arr[j];
                if(curr==0){
                    System.out.println(i +" "+j);
                    break;
                }
            }
        }
    }
}
