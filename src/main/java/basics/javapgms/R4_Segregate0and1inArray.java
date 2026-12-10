package basics.javapgms;

import org.testng.annotations.Test;

import java.util.Arrays;

/**
 * Move all 0s to the left and all 1s to the right (two-pointer partition).
 *
 * <p>{@code main} uses left/right pointers; the test method uses a slower
 * one-pass swap with a "next zero position" index. Both run in O(n).
 */
public class R4_Segregate0and1inArray {
    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 1, 0, 0, 0};
        int left = 0;
        int right = arr.length - 1;

        System.out.println("Before: => " + Arrays.toString(arr));

        while (left < right) {
            // Move left forward if already 0
            while (arr[left] == 0 && left < right) {
                left++;
            }

            // Move right backward if already 1
            while (arr[right] == 1 && left < right) {
                right--;
            }

            // Now left points to 1 and right points to 0, so swap
            if (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        System.out.println("After: => " + Arrays.toString(arr));
    }

    @Test
    public void Rough() {
        int[] arr = {1, 0, 1, 1, 0, 0, 0};

        System.out.println(Arrays.toString(arr));
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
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
