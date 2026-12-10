package basics.javapgms;

import java.util.Scanner;

/**
 * Count the digits of a number by repeatedly dividing by 10.
 * Uses Scanner for console input, so run it interactively.
 */
public class R_XCountNumberOFDigits {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the num:=>");
        int num=sc.nextInt();
        int digits=0;
        while(num!=0){
            digits++;
            num=num/10;
        }
        System.out.println(digits);

        sc.close();
    }
}
