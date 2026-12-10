package restassured;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

/**
 * JsonPath GPath practice: indexed access plus filters over an inline JSON array.
 *
 * <p>{@code findAll{it -> it.userName=='sumit'}} keeps the matching objects, so a
 * trailing {@code .Salary} (or {@code .office}) projects just that field from each
 * match.
 */
public class Rough {

    @Test
    public void Rough1() throws JsonProcessingException {

        String str = """

                [
                {
                "userName": "sumit",
                 "Salary": 2000,

                 "address":{
                  "home":"bhandara",
                  "office":"pune"

                 }
                }
                ,

                {
                 "userName": "Neha",
                 "Salary": 10,
                  "address":{
                  "home":"nasik",
                  "office":"mumbai"

                 }
                },

                 {
                 "userName": "sumit",
                 "Salary": 10,
                  "address":{
                  "home":"bhandara",
                  "office":"pune"

                 }
                }
                ]

                """;

        JsonPath jsonPath=JsonPath.from(str);

        System.out.println(jsonPath.getString("[0].userName"));
        System.out.println(jsonPath.getString("[1].Salary"));

        System.out.println(jsonPath.getList("findAll{it->it.userName=='sumit'}.Salary"));//[2000, 10]

        System.out.println(jsonPath.getList("address.findAll{it->it.home=='bhandara'}"));//
        //[{home=bhandara, office=pune}, {home=bhandara, office=pune}]

        System.out.println(jsonPath.getList("address.findAll{it->it.home=='bhandara'}.office"));
        //[pune, pune]
    }

}
