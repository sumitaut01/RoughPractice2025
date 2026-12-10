package basics.javapgms.citi_preparation.pgms.whatsapp;

/**
 * Eager-initialized singleton (a.k.a. static-holder style): the single instance is
 * created when the class is loaded, so it is inherently thread-safe but is created
 * even if never used.
 */
public class SingletonEager {

    private static final SingletonEager instance=new SingletonEager();
    private SingletonEager(){};
    public static SingletonEager getSingletonEager(){
       return instance;
        }
    }
