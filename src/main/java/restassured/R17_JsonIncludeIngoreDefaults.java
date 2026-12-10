package restassured;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Jackson {@code @JsonInclude(NON_DEFAULT)} example.
 *
 * <p>Fields still holding their default value (0, null, false) are left out of
 * the JSON. Here only the name is set, so salary and role disappear.
 */
public class R17_JsonIncludeIngoreDefaults {
    public static void main(String[] args) throws JsonProcessingException {
        Employee emp=new Employee();
        emp.setName("Sumit");
        ObjectMapper mapper = new ObjectMapper();
       // mapper.setSerializationInclusion(JsonInclude.Include.NON_DEFAULT);
        String json = mapper.writeValueAsString(emp);
        System.out.println(json);//{"name":"Sumit"}  Ignored default values. Notice we only have set name
    }
}

@JsonInclude(JsonInclude.Include.NON_DEFAULT)
class Employee{
    String name;
    int salary;
    String role;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}
