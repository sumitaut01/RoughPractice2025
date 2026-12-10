package restassured;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

import static io.restassured.RestAssured.given;

/**
 * Rest Assured Filter example: wrap every request to measure its duration.
 *
 * <p>Filters run before/after the HTTP call, which makes them ideal for
 * logging, timing and auth. NOTE: no base URI is set in main(), so the relative
 * "/price" call has no host.
 */
public class TimingFilter implements Filter {

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        long start = System.currentTimeMillis();
        // Continue the filter chain and capture the real response.
        Response response = ctx.next(requestSpec, responseSpec);
        long end = System.currentTimeMillis();

        System.out.println("API: " + requestSpec.getURI());
        System.out.println("Time taken: " + (end - start) + " ms");

        return response;
    }

    public static void main(String[] args) {

        given()
                .filter(new TimingFilter())
                .when()
                .get("/price");
    }
}
