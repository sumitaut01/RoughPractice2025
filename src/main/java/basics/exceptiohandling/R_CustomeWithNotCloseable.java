package basics.exceptiohandling;

/**
 * Shows why a custom class cannot be used in try-with-resources unless it implements
 * {@link AutoCloseable}/{@link java.io.Closeable}. The commented try block would not
 * compile because {@link MyException} does not implement AutoCloseable.
 */
public class R_CustomeWithNotCloseable {

    public static void main(String[] args) {

//        try(MyException exception=new MyException()){
//          // will error out as autoclosesabe is not implemented by class name mentioned in try with resources
//
//        }
//        catch (Exception e){
//
//        }

    }
}

class MyException {
String msg;
    }
