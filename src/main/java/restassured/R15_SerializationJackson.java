package restassured;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import lombok.Getter;
import lombok.Setter;

/**
 * Jackson serialization examples.
 *
 * <p>Two ways to turn a Java object into JSON:
 * <ol>
 *   <li>{@link ObjectMapper#writeValueAsString(Object)} converts it yourself</li>
 *   <li>pass the object straight to Rest Assured's {@code body(...)}, which uses
 *       Jackson internally</li>
 * </ol>
 * Serialization only needs getters/fields; deserialization also needs a no-arg
 * constructor.
 */
public class R15_SerializationJackson {

    public static void main(String[] args) throws JsonProcessingException {

        Student stu = new Student("Sumit", 12);
        ObjectMapper objectMapper = new ObjectMapper();
        String deser = objectMapper.writeValueAsString(stu);
        System.out.println(deser);//{"name":"Sumit","age":12}

        // with object only. not converting to string.. jackson takes care of it
        //jackson needs getters and setters else we get  No serializer found for class restassured.UserDemo
        //Serialization does not need default constructor
        //Deser will need no args constructor unless you are using some other alternatives
        serialization();

    }

    /** Sends the POJO directly as the request body to reqres.in /register. */
    public static void serialization() {
        // We can pass the Java object directly; Jackson does the conversion.
        // x-api-key: reqres-free-v1
        UserDemo demo=new UserDemo("sumit", "s@s.com","pass");
        int status=RestAssured.given().baseUri("https://reqres.in")
                .header("x-api-key", "reqres-free-v1").contentType(ContentType.JSON)
                .body(demo)
                .post("/register").getStatusCode();

        System.out.println(status);
    }
}

/** Request body POJO used by {@link R15_SerializationJackson}. */
class UserDemo {
    @Getter
    @Setter
    String username;
    String email;
    String password;

    // Jackson deserialization needs this; it is commented out on purpose here.
    // public UserDemo(){};

    public UserDemo(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }
}
