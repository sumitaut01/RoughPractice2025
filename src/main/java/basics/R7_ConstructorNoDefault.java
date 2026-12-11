package basics;

/**
 * When a parent has only a parameterized constructor (no default), the child constructor
 * must explicitly call {@code super(age, name)} - otherwise it will not compile. This
 * demonstrates that no implicit default constructor exists in the parent.
 */
public class R7_ConstructorNoDefault {

    int age;
    String name;

    public R7_ConstructorNoDefault(int age, String name) {
        this.age = age;
        this.name = name;
    }
}

class Demo extends  R7_ConstructorNoDefault{


    public Demo(int age, String name) {
        super(age, name);// if we dont do this compiler will error out or will ask us to introduce aa default
        // constor in parent
    }
}
