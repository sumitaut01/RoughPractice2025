package basics;

/**
 * Ternary (conditional) operator: {@code cond ? a : b}. Shows a simple boolean case, a nested
 * ternary classifying a number as positive/negative/zero, and a chain that maps an environment
 * name to its value (the last branch handles unknown). Nested ternaries are concise but
 * hurt readability quickly - prefer if/else or switch for more than two levels.
 */
public class R_XTernaryOps {

    public static void main(String[] args) {

        System.out.println(1>2?true:false);//false
        int x=10;
        String result = (x > 0) ? "positive" : (x < 0) ? "negative" : "zero";
        System.out.println(result);

        String env="qa";
         String en = env.equals("qa") ? "qa"
                : env.equals("uat") ? "uat"
                : env.equals("prod") ? "prod"
                : "unknown";
    }
}
