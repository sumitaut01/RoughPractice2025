package restassuredworkvalidations;

import io.restassured.response.Response;

import java.io.InputStream;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

/**
 * Validates a response body against a JSON Schema file.
 *
 * <p>{@link #matchesJsonSchema(InputStream)} comes from the Rest Assured
 * json-schema-validator module. The schema is looked up on the test classpath,
 * i.e. in {@code src/test/resources} (for example
 * {@code orders_response_schema.json}).
 */
public class SchemaValidator {

    // Schema path: schemas/{env}/{country}/{schemaFile}
    /**
     * Loads the schema from the classpath and asserts that the response body
     * matches it. Throws immediately if the schema file cannot be found.
     */
    public static void validate(Response response, String schemaFileName) {

        // getClassLoader().getResourceAsStream() resolves files copied from
        // src/test/resources to target/test-classes.
        InputStream schemaStream = SchemaValidator.class
                .getClassLoader()
                .getResourceAsStream(schemaFileName);

        if (schemaStream == null) {
            throw new RuntimeException("Schema file not found: " + schemaFileName);
        }
        // Schema validation failure is a hard assertion (fails the test).
        response.then().assertThat()
                .body(matchesJsonSchema(schemaStream));
    }
}