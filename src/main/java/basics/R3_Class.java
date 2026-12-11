package basics;

/**
 * Instance vs static (class) members. Each object has its own {@code count} (resets per
 * object), while {@code staticCount} is shared across all objects. A static method cannot
 * read an instance field. Run the main method to see the two counters diverge.
 */
public class R3_Class {
    int count;               // instance field: one copy per object
    static int  staticCount; // static field: one copy shared by the whole class
    public  void  method1(){
        count++;
        System.out.println("count is "+count);

    }

    public  void  method2(){
         count++;
        System.out.println("count is "+count);
    }

    public  static void  method3(){
        //staticCount = count++;//not allowed. static field from non static context
        staticCount++; // static methods can only touch static state
        System.out.println("staticCount is "+staticCount);
    }


    public static void main(String[] args) {
        R3_Class r3Class=new R3_Class();
        r3Class.method1();//1
        r3Class.method1();//2
        r3Class.method2();//3
        R3_Class.method3();//1
        R3_Class.method3();//2

        R3_Class obj2=new R3_Class();
        obj2.method1();//1
        obj2.method2();//2
        R3_Class.method3();// 3 increments ststic one

    }

}
