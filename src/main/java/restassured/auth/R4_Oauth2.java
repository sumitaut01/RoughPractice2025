package restassured.auth;

import io.restassured.RestAssured;

/**
 * OAuth 2.0 bearer token via {@code auth().oauth2(token)}.
 *
 * <p>Rest Assured adds {@code Authorization: Bearer <token>} for you. NOTE: the
 * token here is a literal placeholder, so the request only works once a real
 * token is supplied.
 */
public class R4_Oauth2 {

    public static void main(String[] args) {
//1

        RestAssured.given()
                .auth()
                .oauth2("<access_token>")//  resuassured internally adds this Authorization: Bearer <token>
                .when()
                .get("https://yourapi.com/protected-endpoint")
                .then()
                .statusCode(200);

        //we can manually add as well given().header("Authorization", "Bearer " + token)
    }
}
