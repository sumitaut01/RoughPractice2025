package restassured;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

/**
 * Header handling with WireMock.
 *
 * <p>Starts WireMock on port 8089 and stubs GET /api/user/1 so it only answers
 * when the request carries {@code Content-Type: application/json}. The example
 * also shows the two ways to read a response header.
 */
public class R14_HeadernHeaders {

    public static void main(String[] args) {

        WireMockServer wireMockServer = new WireMockServer(8089); // custom port
        wireMockServer.start();
        // Stub only matches if the request has this exact Content-Type header.
        wireMockServer.stubFor(get(urlEqualTo("/api/user/1"))
                .withHeader("Content-Type", equalTo("application/json"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("{ \"id\": 1, \"name\": \"Sumit\" }")));

        RequestSpecification request= RestAssured.given();
        request.baseUri("http://localhost:8089/");
        // NOTE: there is a trailing space here, so this path does not match the stub.
        request.basePath("/api/user/1 ");
       // request.header(new Header("Content-Type", "application/jso"));
        //Content-Type: application/json
        // | Content-Type: application/jso; charset=ISO-8859-1   <<<<< Header does not match

        request.header(new Header("Content-Type", "application/json"));
        request.get().then().log().all();
        //HTTP/1.1 200 OK
        //Content-Type: application/json
        //Matched-Stub-Id: ae014b20-e52c-4f75-b870-54831c7ecd99
        //Content-Encoding: gzip
        //Transfer-Encoding: chunked
        //
        //{
        //    "id": 1,
        //    "name": "Sumit"
        //}

        Response response=request.get();
        // Both return the same header value; get() is case-insensitive by name.
        String v1 = response.getHeaders().get("Content-Type").getValue();
        String v2 = response.getHeaders().getValue("Content-Type");

        // NOTE: missing wireMockServer.stop() - the server keeps running until JVM exit.
    }
}
