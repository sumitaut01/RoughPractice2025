package basics;

/**
 * Extending an abstract class: {@code RoughBasics} must implement {@code myAbsMethod()} and
 * its constructor chains to {@code super(name)} first. Shows the parent constructor running
 * before the child's body. Run the main method to see the sequence.
 */
public class RoughBasics extends  MyAbstract  {
    int age;
    RoughBasics(int age,String name){
     super(name); // must call the parent constructor first
        System.out.println("Constructor in child called with age: "+age  +" name:"+name);
    }

    @Override
    void myAbsMethod() {
        System.out.println("Abstract implemented");
    }


    public static void main(String[] args) {
        RoughBasics r1=new RoughBasics(40,"sumit");
    }
}


abstract class MyAbstract {
    String name;
    abstract void myAbsMethod();
     void myNonAbsMethod(){
         System.out.println("this is no abstract method");
     }
    MyAbstract(String name){
        this.name=name;
        System.out.println("constructor from parentcalled.. value field initialized with "+name);
    }
}
