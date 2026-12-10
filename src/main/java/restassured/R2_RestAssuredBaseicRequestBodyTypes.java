package restassured;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

/**
 * Request-body types: build JSON with org.json.simple's JSONObject.
 *
 * <p>The serialized string can be passed to Rest Assured's {@code body(...)}.
 * Other options are POJOs, Maps and raw JSON strings.
 */
public class R2_RestAssuredBaseicRequestBodyTypes {

    @Test
    public void withJsonObject(){

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("username", "sumit");
        jsonObject.put("lastname", "raut");
        System.out.println(jsonObject.toJSONString());//{"username":"sumit","lastname":"raut"}
        // this can be passed in bosy jsonObject.toJSONString()

    }

}
