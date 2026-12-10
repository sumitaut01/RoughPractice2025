package basics.javapgms;

import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Three ways to reverse a number:
 * <ul>
 *   <li>reverse the digits as a String via Collections.reverse,</li>
 *   <li>arithmetic loop ({@code rev = rev*10 + num%10}), repeated in two tests.</li>
 * </ul>
 */
public class ReverseNumber {
    public static void main(String[] args) {
        int num = 12345;

        String s = String.valueOf(num);
        List<String> list = Arrays.asList(s.split(""));

        Collections.reverse(list);

        String result = String.join("", list);
        System.out.println(result); // 54321
    }

    @Test
    public void Rough(){
      int num=5432;

      int rev=0;
      while(num>0){
          // Peel off the last digit and append it to the reversed value.
          rev=rev*10 + num%10;
          num=num/10;
      }
        System.out.println(rev);//2345

    }

    @Test
    public void Rough120826(){
        int num=5432;
        int rev=0;
        System.out.println(num);

        while(num>0){
           rev=rev*10+ num%10;
            num=num/10;
        }

        System.out.println(rev);

    }
}
