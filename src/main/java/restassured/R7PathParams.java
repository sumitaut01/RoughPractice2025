package restassured;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

/**
 * Path-parameter example using WireMock.
 *
 * <p>A path parameter is a placeholder inside the URL (e.g. /api/{version}/...)
 * that is replaced with a real value. Prefer this over string concatenation
 * because it keeps the URL template readable.
 *
 * <p>NOTE: this demo starts WireMock on port 8090 but sends the request to 8089,
 * so it fails until both ports match.
 */
public class R7PathParams {
//http://localhost:8089/api/user/create
    public static void main(String[] args) {

        //Prefer using path parameter for path segments:

                WireMockServer wireMockServer = new WireMockServer(8090);
                wireMockServer.start();
                // Stub matches POST /api/1/user/create with this exact JSON body.
                wireMockServer.stubFor(post(urlEqualTo("/api/1/user/create"))
                        .withHeader("Content-Type", equalTo("application/json"))
                        .withRequestBody(equalToJson("{ \"name\": \"Sumit\" }"))
                        .willReturn(aResponse()
                                .withStatus(201)
                                .withHeader("Content-Type", "application/json")
                                .withBody("{ \"message\": \"User created successfully\" }"))
                );
                // NOTE: the message says 8089 but the server above uses 8090.
                System.out.println("WireMock is running on http://localhost:8089");

        RequestSpecification request = RestAssured.given();

        request.contentType(ContentType.JSON);
        request.baseUri("http://localhost:8089");
        request.basePath("/api/");
        request.pathParam("endPoint", "1");

        request.body("{ \"name\": \"Sumit\" }");
        request.log().all();
        /*

         */
        // {endPoint} is replaced by the value set with pathParam above.
        // NOTE: baseUri still points at 8089 while WireMock listens on 8090.
        Response response = request.post("{endPoint}"+"/user/create");

        response.then().log().body();//prints the 201 response body

        wireMockServer.stop();

            }
        }
