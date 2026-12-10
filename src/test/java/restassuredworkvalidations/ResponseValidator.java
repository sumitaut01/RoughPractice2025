package restassuredworkvalidations;

import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import java.util.List;

/**
 * Reusable assertion helper for Rest Assured {@link Response} objects.
 *
 * <p>It uses TestNG's {@link SoftAssert}, so every check runs even if one fails.
 * You must call {@link #validate()} at the end to actually report the collected
 * failures - otherwise the assertions are silently discarded.
 *
 * <p>Usage:
 * <pre>{@code
 * new ResponseValidator(response)
 *         .statusCode(200)
 *         .fieldExists("id")
 *         .validate();   // <- required
 * }</pre>
 */
public class ResponseValidator {
    private  Response response;
    private  SoftAssert softAssert;
    // Builder-style — chain validations
    public ResponseValidator(Response response) {
        this.response = response;
        // Every validator gets its own SoftAssert unless one is shared in.
        this.softAssert = new SoftAssert();
    }

    /** Lets several validators share one SoftAssert so validate() reports them together. */
    public ResponseValidator(Response response,SoftAssert softAssert) {
        this.response = response;
        this.softAssert = softAssert;
    }

    // ── Status Code ────────────────────────────────────────

    /** Checks the HTTP status code (200, 201, 404, ...). */
    public ResponseValidator statusCode(int expected) {
        softAssert.assertEquals(response.statusCode(), expected,
            "Status code mismatch. Body: " + response.asPrettyString());
        return this;
    }

    // ── Response Time ──────────────────────────────────────

    /** Checks that the response came back faster than the given milliseconds. */
    public ResponseValidator responseTimeBelow(long milliseconds) {
        softAssert.assertTrue(response.time() < milliseconds,
            "Response time " + response.time() + "ms exceeded " + milliseconds + "ms");
        return this;
    }

    // ── Header Checks ──────────────────────────────────────

    /** Checks that a header exists and has exactly the expected value. */
    public ResponseValidator hasHeader(String headerName, String expectedValue) {
        softAssert.assertEquals(response.header(headerName), expectedValue,
            "Header mismatch for: " + headerName);
        return this;
    }

    /** Checks that a header exists (any value). */
    public ResponseValidator hasHeader(String headerName) {
        softAssert.assertNotNull(response.header(headerName),
            "Expected header missing: " + headerName);
        return this;
    }

    // ── Field Existence ────────────────────────────────────

    /** Checks that the JSON path exists and is not null, e.g. "data.id". */
    public ResponseValidator fieldExists(String jsonPath) {
        Object value = response.jsonPath().get(jsonPath);
        softAssert.assertNotNull(value, "Field not found in response: " + jsonPath);
        return this;
    }

    /** Checks that the JSON path exists and is neither null nor empty. */
    public ResponseValidator fieldNotNull(String jsonPath) {
        String value = response.jsonPath().getString(jsonPath);
        softAssert.assertNotNull(value, "Field is null: " + jsonPath);
        softAssert.assertFalse(value.isEmpty(), "Field is empty: " + jsonPath);
        return this;
    }

    // ── Field Value Checks ─────────────────────────────────

    /** Checks that the value at jsonPath equals the expected object. */
    public ResponseValidator fieldEquals(String jsonPath, Object expected) {
        Object actual = response.jsonPath().get(jsonPath);
        softAssert.assertEquals(actual, expected,
            "Mismatch at [" + jsonPath + "]. Expected: " + expected + ", Actual: " + actual);
        return this;
    }

    /** Checks that the string at jsonPath contains the given substring. */
    public ResponseValidator fieldContains(String jsonPath, String substring) {
        String actual = response.jsonPath().getString(jsonPath);
        softAssert.assertTrue(actual != null && actual.contains(substring),
            "Field [" + jsonPath + "] = '" + actual + "' does not contain '" + substring + "'");
        return this;
    }

    /** Checks that the JSON array at jsonPath exists and has at least one item. */
    public ResponseValidator listNotEmpty(String jsonPath) {
        List<?> list = response.jsonPath().getList(jsonPath);
        softAssert.assertNotNull(list, "List is null at: " + jsonPath);
        softAssert.assertFalse(list.isEmpty(), "List is empty at: " + jsonPath);
        return this;
    }

    /** Checks the number of items in the JSON array at jsonPath. */
    public ResponseValidator listSize(String jsonPath, int expectedSize) {
        List<?> list = response.jsonPath().getList(jsonPath);
        softAssert.assertEquals(list.size(), expectedSize,
            "List size mismatch at: " + jsonPath);
        return this;
    }

    // ── Deserialize to POJO ────────────────────────────────

    /** Converts the response body into the given POJO class (Jackson). */
    public <T> T as(Class<T> clazz) {
        return response.as(clazz);
    }

    // ── Extract values ────────────────────────────────────

    /** Returns one value from the body as a String. */
    public String extract(String jsonPath) {
        return response.jsonPath().getString(jsonPath);
    }

    // ── Finalize (triggers all soft asserts) ──────────────

    /**
     * Reports every failure collected by the soft assertions.
     * IMPORTANT: call this once at the end of each validation chain.
     */
    public void validate() {
        softAssert.assertAll();
    }
}