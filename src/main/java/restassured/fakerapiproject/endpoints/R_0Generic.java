package restassured.fakerapiproject.endpoints;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

/**
 * Generic endpoint helper for the FakeStore API: a reusable GET /products call
 * returning the raw {@link Response} so callers/tests can assert on it.
 */
public class R_0Generic {

    public static Response getProducts(){
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .baseUri("https://fakestoreapi.com/")
                .get("/products");
    }
}
