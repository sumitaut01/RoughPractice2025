package restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

/**
 * Logging example.
 *
 * <p>{@code log().all()} prints the request; {@code log().ifValidationFails()}
 * prints the response only when an assertion fails. NOTE: both tests are
 * identical (empty baseUri/body), so the "Pass" and "Fail" names are misleading.
 */
public class logifFails {

  @Test
          public void Pass(){

        RestAssured.given().
                baseUri("").basePath("")
                // .header("").
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("").log().all()
                .post()
                .then().log().ifValidationFails();

    }

    @Test
    public void Fail(){
        RestAssured.given().
                baseUri("").basePath("")
                // .header("").
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("").log().all()
                .post()
                .then().log().ifValidationFails();

    }
}
