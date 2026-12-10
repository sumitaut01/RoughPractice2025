package restassured.roughpractice.serialization;

/**
 * POJO for a gorest.co.in user (the JSON field comments show the shape of each
 * value). Hand-written getters/setters plus toString so it works with Jackson
 * and prints nicely in logs.
 *
 * <p>Field order here does not have to match the JSON; Jackson matches by name.
 */
public class Users {
        Integer id;
        String name;//"name": "Hamsini Acharya DDS",
        String email;//: "acharya_hamsini_dds@little.test",
        String gender;//"gender": "male",
        String status;//"status": "active"

    public Users(){};
    public Users(Integer id, String name, String email, String gender, String status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.gender = gender;
        this.status = status;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Users{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
