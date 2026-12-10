package restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.eclipse.jetty.http.HttpTester;

/**
 * Rest Assured basics: build a request specification, send a GET and read the
 * raw response body.
 *
 * <p>Rest Assured uses the same structure for every HTTP verb:
 * {@code given()} (request) -> {@code when()/get()} (action) -> {@code then()}
 * (assertions). This example keeps the request and response in variables so
 * each step is easy to inspect.
 */
public class R2_RestAssuredBasic {


    public static void main(String[] args) {
        // RequestSpecification = reusable request settings (base URI, headers...).
        RequestSpecification request=RestAssured.given();
        request.baseUri("https://stapi.co/");
        request.basePath("api/v1/rest/season/search");
        // Accept tells the server which response format we want.
        request.accept(ContentType.JSON);
//        request.accept(ContentType.HTML);
//        A 406 Not Acceptable HTTP status code means:
//        The server cannot produce a response matching the list of acceptable values defined in the request's Accept header.
       Response response = request.get();
        // Status code = HTTP result (200 OK, 404 Not Found, 406 Not Acceptable...).
        System.out.println(response.getStatusCode());
        // asString() returns the body exactly as received (useful for debugging).
        System.out.println(response.asString()); //remeber to string with get object.. as string gives body as is
    }
}
