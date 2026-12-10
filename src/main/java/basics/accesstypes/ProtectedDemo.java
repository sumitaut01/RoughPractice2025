package basics.accesstypes;

class Vehicle {
    protected int speed=10; // protected member
}

class Bike extends Vehicle {
    void setSpeed(int s)
    {
        speed = s; // accessible in subclass
    }

    int getSpeed()
    {
        return speed; // accessible in subclass
    }
}

/**
 * {@code protected} access: a protected field in {@link Vehicle} is usable by a subclass
 * ({@link Bike}, even in another package) and by classes in the same package. Since
 * ProtectedDemo is in the same package, it can also read {@code v.speed} directly.
 */
public class ProtectedDemo {
    public static void main(String[] args){

        Bike b = new Bike();
        b.setSpeed(100);
        System.out.println("Access via subclass method: "
                           + b.getSpeed());

        Vehicle v = new Vehicle();
        System.out.println(v.speed);

        //Access via subclass method: 100
        //10
    }
}
