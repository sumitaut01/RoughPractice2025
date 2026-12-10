package basics;

import java.util.Date;

/**
 * Access modifiers within a package: {@code age} is package-private (default), {@code name}
 * is {@code protected} and {@code dob} is {@code private}. The subclass
 * {@link R_XAccess_Child} can read the default and protected members but not the private
 * {@code methodOne()}.
 */
public class R_XAccess {
    int age;
    protected String name;
    private Date dob;

    private void methodOne(){
        System.out.println("private method");
    }

}

class R_XAccess_Child extends  R_XAccess{
    public void setData(){
        System.out.println(name);//coming from parent protected
        System.out.println(age);//from parent
        //methodone();//not accesible
    }
}
