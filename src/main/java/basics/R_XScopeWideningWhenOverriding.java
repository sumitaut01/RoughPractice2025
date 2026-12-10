package basics;

/**
 * Visibility rule for overriding: an override may WIDEN access (protected -&gt; public) but not
 * NARROW it. {@code Human.method1} is public, so {@code Male} cannot override it as
 * {@code protected} - the commented code shows the compiler error. The demo class itself is
 * empty because the lesson is in that commented-out error.
 */
public class R_XScopeWideningWhenOverriding {

}

class Human{
 public void method1(){
     System.out.println("Some impl");
 }
}

class Male extends Human{

//    @Override
//    protected void method1(){
//        //'method1()' in 'basics.Male' clashes with 'method1()' in 'basics.Human';
//        // attempting to assign weaker access privileges ('protected'); was 'public'
//        System.out.println("Some impl");
//    }
}
