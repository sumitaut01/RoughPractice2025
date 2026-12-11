package basics;

import java.util.Scanner;

/**
 * Reading console input with {@link java.util.Scanner}. After {@code nextInt()} /
 * {@code nextDouble()} consume the tokens, an extra {@code nextLine()} is required to
 * swallow the leftover newline before reading a full line - the in-line comment explains
 * why. Run main and type input to see the values echoed back.
 */
public class ScannerDemo {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int i = scan.nextInt();   // reads an int token, leaves the newline in the buffer
        double d = scan.nextDouble();
        scan.nextLine(); // ##necessary - consumes the leftover newline so the next nextLine() works
		/*
		 * Note: If you use the nextLine() method immediately following the nextInt()
		 * method, recall that nextInt() reads integer tokens; because of this, the last
		 * newline character for that line of integer input is still queued in the input
		 * buffer and the next nextLine() will be reading the remainder of the integer
		 * line (which is empty).
		 */
        
        
       String s=scan.nextLine();
       
       scan.close();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
