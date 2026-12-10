package basics.javapgms;

/**
 * Find "leaders" in an array: elements greater than every element to their right.
 *
 * <p>Scan from the right while tracking the running maximum. NOTE: the last
 * element is always a leader but is not printed here (the loop starts at
 * length-2), so the output omits it.
 */
public class R11_LeaderInArray {

    public static void main(String[] args) {

        int []arr= new int[]{16, 17, 5, 4, 3, 2};

        int max=arr[arr.length-1];
        // Walk right-to-left; an element is a leader if it beats the max so far.
        for(int i=arr.length-2;i>=0;i--){
         if(arr[i]>max){
             System.out.println(arr[i]);
             max=arr[i];
         }
        }
    }
}
//3
//4
//5
//17
