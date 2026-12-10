package restassured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.io.File;
import static io.restassured.RestAssured.given;

/**
 * Survey of Rest Assured HTTP verbs: GET, multipart file upload and an
 * authenticated POST.
 *
 * <p>{@link #setRequestSpecification()} centralises the base URI/path so each
 * call only supplies its own path. Some methods are intentionally empty
 * placeholders; the working ones are called from {@code main}.
 */
public class R25_AllVerbs {

    public static void main(String[] args) {
        //1
       getDemo();

        //2 File upload
        Response resp= postFileUpload();
        System.out.println(resp.asString());//{"filename":"SerializationAndDeserialization.docx","size":"17894","status":"uploaded"}

        //3 Post with Authorization
         resp= postWithAuthorization();
        System.out.println(resp.asString());

    }

    /** Shared request setup: same base URI and base path for every call. */
    public static RequestSpecification setRequestSpecification(){
      return  given().baseUri("http://localhost:8080/").basePath("api/");
    }

    /** GET /api/hello and print status + body. */
    public static void getDemo(){
    Response resp=setRequestSpecification().get("/hello");
        System.out.println(resp.getStatusCode());
        System.out.println(resp.asString());
        //200
        //{"message":"Hello from GET endpoint!"}

    }

    /** Placeholder for a JSON POST example (not implemented). */
    public void postDemo(){

    }

    /** Placeholder for a text-body POST example (not implemented). */
    public void postText(){

    }

    /**
     * Multipart upload. NOTE: the file path is absolute and specific to this
     * machine, so it must be changed before running elsewhere.
     */
    public static Response postFileUpload(){
        File file=new File("D:\\Resurrection 2025\\APISpringBoot\\RestApiPractice\\src\\main\\resources\\SerializationAndDeserialization.docx");
      return   setRequestSpecification().multiPart(file).
        multiPart("description", "description")
                .post("upload");

    }

    /** POST with a Bearer token and a JSON string body. */
    public static Response postWithAuthorization(){
        return   setRequestSpecification().header("Authorization","Bearer secret")
                .contentType(ContentType.JSON)
                .body("{ \"name\": \"Sumit\", \"age\": 30 }")
                .post("secure-data");

    }
}
