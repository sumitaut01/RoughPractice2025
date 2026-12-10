package basics.style_object_creation;

/**
 * Simple POJO with a custom {@code toString()} used by {@link Driver}'s anonymous-class
 * initializer. The commented constructor shows the more conventional way to set the fields.
 */
public class One {

    String name;
    int age;

    @Override
    public String toString() {
        return "One{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

//    public One(String x,int y){
//
//        this.name=x;
//        this.age=y;
//    }
}
