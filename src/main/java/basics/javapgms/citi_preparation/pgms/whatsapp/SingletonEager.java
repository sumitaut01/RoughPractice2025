package basics.javapgms.citi_preparation.pgms.whatsapp;

public class SingletonEager {

    private static final SingletonEager instance=new SingletonEager();
    private SingletonEager(){};
    public static SingletonEager getSingletonEager(){
       return instance;
        }
    }

