package basics;

import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Constructor/method references as lambdas: {@code ShortHandWork::new} is shorthand for
 * {@code name -&gt; new ShortHandWork(name)} and is only valid as a {@code Function<String,
 * ShortHandWork>} because the constructor takes one argument. A {@code Supplier} (commented
 * out) cannot be used here because Supplier takes no arguments. The created object is
 * discarded.
 */
public class R_XShortHand {

    public static void main(String[] args) {

     //   Supplier<ShortHandWork> supp=ShortHandWork::new;//supplier cant work with argument constructor
// public ShortHandWork(String name){
//        this.name=name;
//    }
        Function<String,ShortHandWork> func=ShortHandWork::new;
        ShortHandWork shortHandWork=func.apply("Sumit");

    }
}

class ShortHandWork{
    static String  staticField;
    String name;
    public ShortHandWork(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}

class Timepass{

    static String  staticField;
    String name;

    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
