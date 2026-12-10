package basics;

/**
 * Minimal covariant override: {@code Strings.method1} keeps the {@code Object} parameter but
 * returns {@code String} (a subtype of Object), so it validly overrides
 * {@code ParentO.method1}. Called through a ParentO reference, dynamic dispatch runs the
 * child version ("from child").
 */
public class OverRidingCovarintObject3StringObject {

    public static void main(String[] args) {
        ParentO p = new Strings();
        p.method1("some");//from child
    }
}

class ParentO{
    public Object method1(Object o){
        System.out.println("from Parent");
        return o;
    }
}

class Strings extends ParentO {

    public String method1(Object o) {
        System.out.println("from child");
        return (String) o;
    }

}
