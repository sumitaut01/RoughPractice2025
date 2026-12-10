package basics.designpattern.factory.car;

/**
 * Factory-pattern example: one place decides which concrete {@link Car} to
 * create, so callers only deal with the Car interface.
 */
public class CarFactory {

   Car getCar(String carType){
       if(carType.equalsIgnoreCase("SUV")){
             return  new Suv();
       } else if (carType.equalsIgnoreCase("Truck")) {
           return  new Truck();
       } else if (carType.equalsIgnoreCase("Sedan")) {
           return  new Sedan();
       }
       // Matching ignores case, so "suv" and "SUV" both work.
       // Unknown types return null (a real factory might throw instead).
       return null;
   }
}
