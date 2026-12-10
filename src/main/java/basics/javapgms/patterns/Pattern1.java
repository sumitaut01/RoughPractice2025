package basics.javapgms.patterns;

/**
 * 1
 * 1 2
 * 1 2 3
 * 1 2 3 4
 * 1 2 3 4 5
 */

/**
 * Right-angled number triangle: row i prints 1..i.
 * <pre>
 * 1
 * 1 2
 * 1 2 3
 * 1 2 3 4
 * 1 2 3 4 5
 * </pre>
 */
public class Pattern1
{
    public static void main( String[] args )
    {
    	for(int i=1;i<6;i++) {
    		for(int j=1;j<=i;j++) {
    			System.out.print(j+" ");
        	}
    		System.out.println("");
    	}
    }
}
