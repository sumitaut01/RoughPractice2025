package basics;
/**
 * What {@code System.out.println()} actually is: a chain of a class field ({@code Out}) on
 * a class ({@code SystemNew}) whose type ({@code PrintStreamNew}) has a {@code println}
 * method. This mock reproduces that structure. Run main to see "PrintStream.println".
 */
public class RX_SysoWork {
    public static void main(String[] args) {
        SystemNew.Out.println(); // class field -> object -> method call, mirroring System.out.println
    }
}

final class SystemNew {
static PrintStreamNew Out;
}

class PrintStreamNew {
     void println() {
        System.out.println("PrintStream.println");
    }
}


