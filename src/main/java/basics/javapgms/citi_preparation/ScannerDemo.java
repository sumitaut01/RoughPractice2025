package basics.javapgms.citi_preparation;

import java.util.Scanner;

/**
 * Read two integers from the console with {@link Scanner} and print their sum.
 * This one blocks waiting for input, so it is a run-by-hand demo rather than a
 * test.
 */
public class ScannerDemo {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first num: ");
        int num1=sc.nextInt();

        System.out.println("Enter second num: ");
        int num2=sc.nextInt();

        System.out.println("Result is: ");
        System.out.println(num1+num2);
    }
}
