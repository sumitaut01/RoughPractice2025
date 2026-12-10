package basics;

import io.restassured.path.json.JsonPath;

/**
 * {@code JsonPath.from(json)} vs. a GPath expression: reading a field across a JSON array
 * returns a List (e.g. age -&gt; [34, 40]), while {@code [0].name} indexes a single element.
 * {@code getInt("age")} works only on a single object, not when multiple values exist
 * (commented failing case).
 */
public class jsonPathFrom {

    public static void main(String[] args) {

        String single= """
                {
                     "name": "Sumit",
                     "age": 34,
                     "salary": 10000
                   }
                """;

        String data = """

                [
                   {
                     "name": "Sumit",
                     "age": 34,
                     "salary": 10000
                   },
                   {
                     "name": "Amit",
                     "age": 40,
                     "salary": 4000
                   }
                 ]

                """;

        System.out.println(JsonPath.from(data).getString("age"));//[34, 40] //notice we used string for double and it works

        System.out.println(JsonPath.from(data).getString("name"));//[Sumit, Amit]

        System.out.println(JsonPath.from(data).getString("[0].name"));//Sumit

        System.out.println(JsonPath.from(data).getString("[1].name"));//Amit

       // System.out.println(JsonPath.from(data).getInt("age"));//failing when muliple objects

        System.out.println(JsonPath.from(single).getInt("age"));// works on single 34

    }
}
