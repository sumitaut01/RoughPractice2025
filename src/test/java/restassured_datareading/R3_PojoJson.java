package restassured_datareading;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojo.PriceRequest;
import pojo.PriceRequestLine;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Converts a JSON array into POJOs and builds a nested request object
 * (PriceRequest contains a list of PriceRequestLine).
 *
 * <p>Data file: {@code src/test/resources/PricingRequestSample.json}.
 * The final POST is commented out, so this test only prints the object.
 */
public class R3_PojoJson {
    /** Builds one PriceRequest per JSON entry from the data provider. */
    @Test(dataProvider = "jsonFlowProvider")
    public void testPriceComparison(Map<String, Object> testData) {
        // 1. Create the Main Request Object
        PriceRequest request = new PriceRequest();
        request.setCountryCode((String) testData.get("countryCode"));
        request.setCompanyCode((String) testData.get("companyCode"));
        request.setCustomerBranch((String) testData.get("customerBranch"));
        request.setCustomerNumber((String) testData.get("customerNumber"));
        request.setOrder((Boolean) testData.get("isOrder"));
        request.setClientSystem((String) testData.get("clientSystem"));

        // 2. Build the List of Products (The nested "priceRequestLines")
        // Let's say your JSON data provides an array of products
        // Unchecked cast: Jackson produced Maps, not typed objects.
        List<Map<String, Object>> productsData = (List<Map<String, Object>>) testData.get("products");

        List<PriceRequestLine> lines = new ArrayList<>();
        for (Map<String, Object> p : productsData) {
            lines.add(new PriceRequestLine(
                    (String) p.get("partNumber"),
                    (Integer) p.get("qty")
            ));
        }

        // 3. Attach the list to the main request
        request.setPriceRequestLines(lines);


        System.out.println(request);

        // 4. Send the Request - RestAssured handles the conversion to JSON automatically
//        given()
//                .contentType("application/json")
//                .body(request)
//                .when()
//                .post("/api/v1/pricing")
//                .then()
//                .statusCode(200);
    }


    /**
     * TestNG data provider: one Map per entry in PricingRequestSample.json.
     */
    @DataProvider(name = "jsonFlowProvider")
    public Iterator<Object[]> getJsonData() throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        // Read the file as a List of Maps
        List<Map<String, Object>> list = mapper.readValue(
                new File("src/test/resources/PricingRequestSample.json"),
                new TypeReference<List<Map<String, Object>>>() {
                }
        );

        // Convert List to Iterator for TestNG
        return list.stream()
                .map(data -> new Object[]{data})
                .iterator();
    }
}
