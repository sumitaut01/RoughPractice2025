package basics;

/**
 * Runtime polymorphism (dynamic method dispatch). A parent reference ({@code Animal})
 * holding a child object ({@code Dog}) runs the child's overridden {@code walk()}, while
 * methods only present in the parent still resolve to the parent. Three cases are shown:
 * parent-to-parent, child-to-child, and parent-to-child. Run the main method to see them.
 */
public class R15_PolyMorphism {
    //runtitme polymorphism //also know as overriding

    public static void main(String[] args) {

        Animal a=new Animal();
        a.walk();//parent walk
        a.nonOverride();//parent specific
//
//        this is from parent:walk
//        this is from parent:nonOverride

        Dog c=new Dog();
        c.walk();// overriden child
        c.childOnlyMethod();//child specific
//        this is from child:walk
//        this is child only method

        Animal a1=new Dog(); // upcast: parent reference to a child object
        a1.walk();// overriden child - decided at runtime by the actual object type
        a1.nonOverride(); // inherited from Animal, not overridden, so parent version runs
//        this is from child:walk
//        this is from parent:nonOverride


    }
}



class Animal{

    public void walk(){
        System.out.println("this is from parent:walk");

    }

    public void nonOverride(){
        System.out.println("this is from parent:nonOverride");
    }
}

class Dog extends Animal{
    public void walk(){
        System.out.println("this is from child:walk");
    }

    public void childOnlyMethod(){
        System.out.println("this is child only method");
    }

}
