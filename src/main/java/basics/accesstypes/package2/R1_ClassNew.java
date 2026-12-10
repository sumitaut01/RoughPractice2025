package basics.accesstypes.package2;

import basics.accesstypes.package1.R1_Class;

/**
 * Cross-package access from package2: reads the {@code public} field {@code data} of
 * {@link R1_Class}, but cannot read the default-access {@code data2} (the compiler error is
 * in the comment). Shows that package-private members are invisible across packages.
 */
public class R1_ClassNew {
    public static void main(String[] args) {

        R1_Class c=new R1_Class();
        System.out.println(c.data); //public field //10
      //  System.out.println(c.data2); //default field   //data2' is not public in 'basics.accesstypes.package1.R1_Class'. Cannot be accessed from outside package
    }
}
