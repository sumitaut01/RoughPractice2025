package basics.javapgms;

import org.testng.annotations.Test;

import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * Segregate an array of 0s and 1s in a single pass, moving 0s to the front.
 *
 * <p>Same partition idea as quicksort: {@code j} tracks the next slot for a 0,
 * and each 0 found is swapped forward. The four test methods are repeated
 * attempts at the same code.
 */
public class R4_SegregateinOneLoop {

    public static void main(String[] args) {

        int[] arr = {0,1,0,1,1,0};//[1, 0, 0, 1, 0]
        int j = 0; // Pointer for the position of the last 0 found
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                // Swap the 0 with the element at position j
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++; // Increment j to the next position for a 0
            }
        }
        System.out.println(Arrays.toString(arr));//[0, 0, 0, 1, 1]
    }

    @Test
    public void rough(){
        int[] arr = {0,1,0,1,1,0};//[1, 0, 0, 1, 0]
        int j = 0; // Pointer for the position of the last 0 found

        System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length;i++){

            if(arr[i]==0) {
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;

                j++;

//[0, 1, 0, 1, 1, 0]
//[0, 0, 0, 1, 1, 1]
            }
        }

        System.out.println(Arrays.toString(arr));
    }

    @Test
    public void Rough2(){

        int[] arr = {0,1,0,1,1,0};//[1, 0, 0, 1, 0]
        int j=0;

        for(int i=0;i<arr.length;i++){

          if(arr[i]==0){
              int temp=arr[i];
              arr[i]=arr[j];
              arr[j]=temp;
              j++;
          }

        }
        System.out.println(Arrays.toString(arr));

    }

    @Test
    public void Rough4(){
        int[] arr = {0,1,0,1,1,0};//[1, 0, 0, 1, 0]
        int j=0;

        for(int i=0;i<arr.length;i++){

            if(arr[i]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }

        System.out.println(Arrays.toString(arr));

    }
}
