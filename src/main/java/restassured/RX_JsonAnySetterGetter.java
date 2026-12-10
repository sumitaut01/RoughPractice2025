package restassured;

import lombok.Data;

/**
 * Skeleton for {@code @JsonAnySetter}/{@code @JsonAnyGetter}: catch-all accessors
 * that map unknown JSON keys into a Map instead of failing on unknown properties.
 *
 * <p>Only the empty {@link University} POJO is defined here; the catch-all body of
 * {@code UniversityWithJsonAnySetterGetter} is left for the exercise.
 */
public class RX_JsonAnySetterGetter {

    public static void main(String[] args) {

    }
}

/**
 * Plain POJO used by this skeleton: name and age map directly from JSON.
 * Note {@code age} is a String even though JSON usually sends a number.
 */
@Data
 class University{
    String name;
    String age;

}

class UniversityWithJsonAnySetterGetter{

}
