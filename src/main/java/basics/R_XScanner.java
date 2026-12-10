package basics;

import java.util.Scanner;

/**
 * Reading console input with {@link java.util.Scanner}: nextLine() for a full line, then
 * nextInt()/nextDouble() for numbers. Requires typed input (a main() that blocks on stdin).
 * NOTE: the Scanner is never closed (minor resource leak); closing System.in is often
 * undesirable, but Scanner should still be closed for file-based use.
 */
public class R_XScanner {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter name= >");
        String name=sc.nextLine();
        System.out.println("name is "+name);

        System.out.println("Enter Age");
        int Age=sc.nextInt();
        System.out.println("Age is "+Age);

        System.out.println("Enter Salary");
        double sal=sc.nextDouble();
        System.out.println("Salary is "+sal);

    }
}
