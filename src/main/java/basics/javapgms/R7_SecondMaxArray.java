package basics.javapgms;

import org.testng.annotations.Test;

import java.util.Arrays;

/**
 * Second-largest element in an array, with several attempts.
 *
 * <p>The two-pointer style (first/second) works for positive numbers. NOTE:
 * {@code secondMax()} seeds max with 0, so it breaks on all-negative arrays; and
 * {@link #Rough140426()} has the classic bug {@code first=a[i]; second=first;}
 * which sets both to the same value.
 */
public class R7_SecondMaxArray {
    public static void main(String[] args) {

        secondMax();

        int a[] = {15, 3, 12, 7};
        int max = Integer.MIN_VALUE;
        int sMax = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (max < a[i]) {
                sMax = max;
                max = a[i];
            } else if (max > a[i] && sMax < a[i]) {
                sMax = a[i];
            }
        }
        System.out.println(Arrays.toString(a));
        System.out.println(max + " " + sMax);
    }

    public static void secondMax() {

        int a[] = {15, 3, 12, 7};

        int max = 0;
        int smax = 0;

//        0 0
//            15 0
//
//            3->
//
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                smax = max;
                max = a[i];
            } else if (a[i] > smax) {
                smax = a[i];
            }
        }
        System.out.println(max + " " + smax);

    }

    @Test
    public void rough() {
        int a[] = {15, 3, 12, 7,99};
        int first = 0, second = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] > first) {
                second = first;
                first = a[i];
            } else {
                if (second < a[i]) {
                    second = a[i];
                }
            }

        }
        System.out.println(first);
        System.out.println(second);

    }

    @Test
    public void Rough140426(){
        int a[] = {15, 3, 12, 7,99};
        int first = 0, second = 0;

        for(int i=0;i<a.length;i++){

          if(a[i]>first){
              // BUG: second must be set to the OLD first before first changes.
              first=a[i];
              second=first;
          }

          else if(a[i]>second){
              second=a[i];
          }
        }

        System.out.println(first);
        System.out.println(second);
    }

    @Test
    public void rough290426(){

        int a[] = {15, 3, 12, 7,99};
        int first = 0, second = 0;

        for( int item :a){

            if(item>first){
                second=first;
                first=item;
            }
            else {
             if(item>second){
                 second=item;
             }
            }

        }

        System.out.println(first);
        System.out.println(second);

    }

    @Test
    public void Rough120826(){
        int a[] = {15, 3, 12, 7,99};
        int first = 0, second = 0;

        for(int i=0;i<a.length;i++){
          if(a[i]>first){
              second=first;
              first=a[i];
          }
          else if(a[i]>second){
              second=a[i];
          }
        }

        System.out.println(first +" "+second);

    }
}
