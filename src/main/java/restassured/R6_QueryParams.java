package restassured;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

/**
 * Query-parameter example using WireMock.
 *
 * <p>A query parameter is appended to the URL after {@code ?} (e.g.
 * /api/user?id=1&amp;role=admin). WireMock can match on those values before it
 * returns the stubbed response.
 */
public class R6_QueryParams {
    //GET http://localhost:8089/api/user?id=1&role=admin

    public static void main(String[] args) {
        WireMockServer wireMockServer = new WireMockServer(8089);
        wireMockServer.start();

        // The stub only matches when BOTH query parameters have these values.
        wireMockServer.stubFor(get(urlPathEqualTo("/api/user"))
                .withQueryParam("id", equalTo("1"))
                .withQueryParam("role", equalTo("admin"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{ \"id\": 1, \"name\": \"Sumit\", \"role\": \"admin\" }")));

        System.out.println("WireMock is running on port 8089");

        RequestSpecification request= RestAssured.given();
        request.baseUri("http://localhost:8089/api/");
        request.basePath("user");
        // Query params are URL-encoded and appended automatically.
        request.queryParam("id",1);
        request.queryParam("role","admin");
        request.accept(ContentType.JSON);

        // log().all() prints the final request, useful to confirm the URL.
        request.log().all();

        /*
        Request method:	GET
Request URI:	http://localhost:8089/api/user?id=1&role=admin
Proxy:			<none>
Request params:	<none>
Query params:	id=1
				role=admin
         */

        Response response = request.get();
        System.out.println(response.getStatusCode());//200
        System.out.println(response.asString());//{"id":1,"name":"Sumit","role":"admin"}

        wireMockServer.stop();

    }
}
