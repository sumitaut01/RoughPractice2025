package basics.apimanager_model.model;

/**
 * Plain POJO/DTO for the API layer (id, name, email, age, role) with getters/setters and an
 * all-args constructor, so Jackson/RestAssured can serialize and deserialize it.
 */
public class User {

    private int id;
    private String name;
    private String email;
    private int age;
    private String role;

    public User(int id, String name, String email, int age, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public String getRole() {
        return role;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // getters and setters
}
