package zzRough;

import org.testng.annotations.Test;

import java.util.Arrays;

/**
 * Two ways to segregate an array of 0s and 1s: a two-pointer swap in main(), and the
 * single-index counting approach in the @Test method. Run main to see the sorted result.
 */
public class R_X01Segregarion {

    public static void main(String[] args) {

        int arr[]={1,0,0,1,0};
        int right=arr.length-1;
        int left=0;

        System.out.println(Arrays.toString(arr));//[1, 0, 0, 1, 0]
        while(left<right){
            while(arr[left]!=1 &&left<right){
                left++;
            }
            while(arr[right]!=0 && left<right){
                right--;
            }
            //now we assume that they can be changed
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }

        System.out.println(Arrays.toString(arr));//[0, 0, 0, 1, 1]
    }





// 1 0 11
    @Test
    public void  rough(){

        int arr[]={1,0,0,1,0};
        int j=0;
        System.out.println(Arrays.toString(arr));

        for(int i=0;i<arr.length;i++){

            if(arr[i]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }



        }


        System.out.println(Arrays.toString(arr));//[0, 0, 0, 1, 1]



    }

}
