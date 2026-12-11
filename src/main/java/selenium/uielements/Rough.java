package selenium.uielements;

import java.math.BigDecimal;

/**
 * BigDecimal demo: why the String constructor is safer than valueOf(double).
 *
 * <p>{@code BigDecimal.valueOf(20.02)} routes through the double's binary form and can
 * lose precision, while {@code new BigDecimal("20.02")} is exact. Run the {@code main}
 * method to inspect both (right-click &gt; Run As &gt; Java Application).
 */
public class Rough {

    public static void main(String[] args) {

        // valueOf(double) converts through the double's binary representation,
        // which can introduce tiny precision errors for values like 20.02.
        BigDecimal db = BigDecimal.valueOf(20.02); // underneath it converts to string

        // The String constructor parses the exact decimal, avoiding double rounding.
        BigDecimal db2 = new BigDecimal("20.02");
    }
}
