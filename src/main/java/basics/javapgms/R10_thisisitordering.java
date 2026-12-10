package basics.javapgms;

import java.util.Arrays;

/**
 * Sort the words of "this is sumit" by length (shortest first): is, this, sumit.
 *
 * <p>Classic selection-style nested loop. NOTE: the inner loop restarts at 1 on
 * every pass instead of i+1, which is wasteful but still correct.
 */
public class R10_thisisitordering {

    public static void main(String[] args) {

        String str="this is sumit";
        // 1 lets try linear search

        String []aStr=str.split(" ");
        // Swap whenever the left word is longer than the right one.
        for(int i=0;i<aStr.length-1;i++){
            for (int j=1;j<aStr.length;j++){
                if(aStr[i].length()>aStr[j].length()){
                    String temp=aStr[i];
                    aStr[i]=aStr[j];
                    aStr[j]=temp;
                }
            }
        }

        System.out.println(Arrays.toString(aStr));//[is, this, sumit]

    }
}
