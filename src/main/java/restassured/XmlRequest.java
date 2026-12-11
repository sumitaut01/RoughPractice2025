package restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

/**
 * Skeleton for an XML/SOAP POST: the request builder has empty URI and body
 * placeholders. See {@code soapproject.R1_Soap} for a working example.
 */
public class XmlRequest {

//https://ecs.syr.edu/faculty/fawcett/handouts/cse686/code/calcWebService/Calc.asmx
    @Test
    public void Test(){

       Response response= RestAssured.given().
                baseUri("").basePath("")
               // .header("").
                .contentType(ContentType.XML)
                .accept(ContentType.XML)
                .body("")
                .post();

       // xmlPath() parses the XML response so fields can be read with XPath/GPath.
       XmlPath xmlPath=response.xmlPath();

    }
}
