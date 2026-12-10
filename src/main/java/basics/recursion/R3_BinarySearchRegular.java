package basics.recursion;

//Find the position (index) of a target element in a sorted array.
//If element not found → return -1.
/**
 * Iterative binary search (despite the "Recursion" package): on a sorted array, compare
 * the target with the middle element and discard the half that cannot contain it, halving
 * the range each step - O(log n). Finds 70 at index 5 in the sample array.
 *
 * <p>NOTE: when the target is missing the loop exits without printing -1, even though the
 * header says it returns -1.
 */
public class R3_BinarySearchRegular {
    public static void main(String[] args) {

        int arr[]={1,2,3,4,66,70,90};
        int find=70;

        int s=0;
        int e=arr.length-1;

        while(s<=e){
           int mid=(s+e)/2;

           if(arr[mid]==find){
               System.out.println(arr[mid]);
               return;
           }
           if(arr[mid]>find){
               e=mid-1;
           }
           else{
               s=mid+1;
           }
        }

    }
}
