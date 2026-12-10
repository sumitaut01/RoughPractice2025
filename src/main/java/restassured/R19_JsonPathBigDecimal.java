package restassured;

import io.restassured.path.json.JsonPath;
import io.restassured.path.json.config.JsonPathConfig;

/**
 * Why money values should be parsed as BigDecimal in JsonPath.
 *
 * <p>By default JsonPath parses JSON numbers as {@code double}, so the GPath filter
 * {@code it.salary == 95000.51} fails (95000.51 is not exactly representable in
 * binary floating point) and returns null. Setting
 * {@code numberReturnType(BIG_DECIMAL)} makes the comparison exact, so the
 * matching name is found.
 *
 * <p>The commented footer shows how to set BigDecimal globally via
 * {@code RestAssured.config}.
 */
public class R19_JsonPathBigDecimal {
    public static void main(String[] args) {

        // ✅ Sample JSON payload
        String response = """
            [
              {
                "name": "Rohit",
                "department": "QA",
                "salary": 85000.50,
                "bonus": 85000.50
              },
              {
                "name": "Mahajan",
                "department": "QA Automation",
                "salary": 95000.51,
                "bonus": 95000.51
              }
            ]
            """;

        System.out.println("=== Default Double precision (may fail) ===");
        // Default parsing: Double rounding makes this comparison fail -> null.
        String name1 = JsonPath.from(response)
                .getString("find { it.salary == 95000.51 }.name");

        System.out.println("Matched Employee (Default): " + name1);

        // BigDecimal parsing: exact comparison finds the record.
        System.out.println("\n=== Using BigDecimal precision (accurate) ===");
        String name2 = JsonPath.from(response)
                .using(JsonPathConfig.jsonPathConfig()
                        .numberReturnType(JsonPathConfig.NumberReturnType.BIG_DECIMAL))
                .getString("find { it.salary == 95000.51 }.name");

        System.out.println("Matched Employee (BigDecimal): " + name2);
    }
}

//=== Default Double precision (may fail) ===
//Matched Employee (Default): null
//
//=== Using BigDecimal precision (accurate) ===
//Matched Employee (BigDecimal): Mahajan

//Explanation
//Mode	Description	Result
//Default JsonPath	Parses numbers as Double, causing floating-point rounding.	null (comparison fails)
//With BigDecimal	Parses numbers with exact precision.	✅ "Mahajan" found
//💡 Optional Improvement
//
//If you deal with money, tax, interest, or discount calculations frequently, you can make BigDecimal parsing global:
//
//import io.restassured.RestAssured;
//import io.restassured.config.JsonConfig;
//
//RestAssured.config = RestAssured.config()
//        .jsonConfig(JsonConfig.jsonConfig()
//                .numberReturnType(JsonPathConfig.NumberReturnType.BIG_DECIMAL));
//
//
//That way, all your RestAssured and JsonPath extractions across tests will automatically use BigDecimal precision.
