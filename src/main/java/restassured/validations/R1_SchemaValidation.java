package restassured.validations;

import java.io.File;
import static io.restassured.RestAssured.with;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

/**
 * Validate a raw JSON string against a schema file with
 * {@code matchesJsonSchema(File)}.
 *
 * <p>The second call uses a body missing the required {@code email} field, so it
 * should fail validation. NOTE (WIP): this uses the static {@code with()} builder
 * without a real request/spec, and the schema file is loaded from
 * {@code src/main/resources/respSchema.json} - if that file is absent the test
 * errors before it can validate anything.
 */
public class R1_SchemaValidation {

    public static void main(String[] args) {

        String resp= """
                {
                "id": 1,
                "name": "Sumit",
                "email": "sumit@example.com"
                }
                """;

        String respMissingEmail= """
                {
                "id": 1,
                "name": "Sumit"
                }
                """;

        String respSchema= """
                {
                "type": "object",
                "properties": {
                "id": { "type": "integer" },
                "name": { "type": "string", "minLength": 1 },
                "email": { "type": "string", "format": "email" }
                },
                "required": ["id", "name", "email"],
                "additionalProperties": false
                }

                """;

        //WIP
        //Note we would need actual endpoints, this dummy implementtion not failing
        // Should pass: valid body against the schema.
        with()
                .body(resp)   // supply raw string
                .then()
                .body(matchesJsonSchema(new File("src/main/resources/respSchema.json")));

        // Should fail: email is required but missing.
        with()
                .body(respMissingEmail)   // supply raw string missing required field email
                .then()
                .body(matchesJsonSchema(new File("src/main/resources/respSchema.json")));

    }
}
