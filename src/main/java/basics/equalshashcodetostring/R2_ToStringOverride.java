package basics.equalshashcodetostring;

import io.restassured.mapper.ObjectMapper;
import io.restassured.mapper.ObjectMapperDeserializationContext;
import io.restassured.mapper.ObjectMapperSerializationContext;
import lombok.Getter;
import lombok.Setter;

/**
 * Overriding {@code toString()} for readable logging: the default Object.toString would
 * print {@code Worker@hash}, but this override prints the fields. The no-arg constructor
 * lets the first line show the default field values (age=0, role='null').
 *
 * <p>NOTE: the three {@code io.restassured.mapper.ObjectMapper*} imports are unused - the
 * class only exercises toString.
 */
public class R2_ToStringOverride {

    public static void main(String[] args) {
        System.out.println(new Worker());//Worker{age=0, role='null'}
        System.out.println(new Worker(32,"QA"));//Worker{age=32, role='QA'}
    }
}

class Worker{
    @Getter
            @Setter
    int age;
    String role;

    public Worker(int age, String role) {
        this.age = age;
        this.role = role;
    }

    public Worker() {
    }

    @Override
    public String toString() {
        return

                "Worker{" +
                "age=" + age +
                ", role='" + role + '\'' +
                '}';
    }
}
