package basics.javapgms;

import org.testng.annotations.Test;

import java.util.Arrays;

/**
 * Rotate an array to the left by a given number of positions.
 *
 * <p>Each output index i receives the element from {@code (i + shift) % length},
 * which wraps the end of the array back to the start.
 */
public class R3_ShiftArraytoLeft {

    public static void main(String[] args) {

        int[] arr = {0, 1, 2, 3, 4, 5};
        System.out.println("Before: " + Arrays.toString(arr));
        int shiftLeft = 1;

        int[] temp = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            // Shift each element to the left by `shiftLeft` positions

            // Prints the source index used for each destination index.
            System.out.println(i+"=>"+(i + shiftLeft) % arr.length);
            temp[i] = arr[(i + shiftLeft) % arr.length];
        }

        System.out.println("After : " + Arrays.toString(temp));
    }

    @Test
    public void rough() {
        //Before: [0, 1, 2, 3, 4, 5]
        //After : [1, 2, 3, 4, 5, 0]

        int arr[]={0, 1, 2, 3, 4, 5};
        int temp[]=new int[arr.length];
        int shiftby=1;

        for(int i=0;i< arr.length;i++){
            temp[i]= arr[ (i+shiftby)%arr.length];
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(temp));

    }

    @Test
    public void Rough(){

        int[] arr = {0, 1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(arr));
        //o/p { 1 ,2,3,4,5 ,0 }
        int []temp=new int[arr.length];
        int shift=1;
        for(int i=0;i<temp.length;i++){
            temp[i]= arr[ (i+shift)% arr.length];
        }
        System.out.println(Arrays.toString(temp));
    }
}
