package restassured;

/**
 * Notes-only file: shows three equivalent ways to reuse a RequestSpecification
 * (direct verb call, {@code given(spec)} and {@code given().spec(spec)}).
 * Every line is commented out, so this class has no runnable code.
 */
public class R3_ReqSpecificationBuilderDemo {
    //
    //                // We can also pass RequestSpecification reference variable in overloaded given() method
    //                Response res2 = RestAssured.given(request1).get();
    //                System.out.println(res2.asString());
    //
    //                // We can also pass RequestSpecification using spec() method
    //                Response res3 = RestAssured.given().spec(request1).get();
    //                System.out.println(res3.asString());

    // // Creating request specification using given()
    //                RequestSpecification request1= RestAssured.given();
    //                // Setting Base URI
    //                request1.baseUri("https://restful-booker.herokuapp.com");
    //                // Setting Base Path
    //                request1.basePath("/booking");
    //
    //
    //                // We can directly call http verbs on RequestSpecification
    //                Response res1= request1.get();
    //                System.out.println(res1.asString());
    //
    //                // We can also pass RequestSpecification reference variable in overloaded given() method
    //                Response res2 = RestAssured.given(request1).get();
    //                System.out.println(res2.asString());
    //
    //                // We can also pass RequestSpecification using spec() method
    //                Response res3 = RestAssured.given().spec(request1).get();
    //                System.out.println(res3.asString());
}
