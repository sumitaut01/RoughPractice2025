package basics.accesstypes.package1;

/**
 * Access modifiers from package1: {@code data} is public (visible anywhere), {@code data2}
 * is package-private/default (visible only within package1), and {@code Default} is a
 * package-private class. package2's {@link basics.accesstypes.package2.R1_ClassNew} can read
 * data but not data2.
 */
public class R1_Class {
    public int data=10;
     int data2=11; //default
}

class Default{
    void print(){
        System.out.println("From package 1: Default Class");
    }
        }
