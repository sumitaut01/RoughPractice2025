package basics.javapgms.patterns;

/**
 * Print a grid of two-digit cells: row index concatenated with column index
 * (00 01 ... 09, then 10 11 ...). Outer loop = rows, inner = columns.
 */
public class Pattern {

	public static void main(String[] args) {

//		00 01 02 03 04 05 06 07 08 09
//		10 11 12 13 14 15 16 17 18 19
//		20 21 22 23 24 25 26 27 28 29
//		30 31 32 33 34 35 36 37 38 39

		for(int i=0;i<=3;i++) {

			for (int j=0;j<=9;j++) {

				System.out.print(i+""+j+" ");
			}

			System.out.println("");
		}

	}

}
