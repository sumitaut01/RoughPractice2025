package basics.javapgms.citi_preparation.pgms.whatsapp;

public class SingletonLazy {
    private volatile static SingletonLazy instance;
    private SingletonLazy(){
    }
    public static SingletonLazy getSingletonLazyInstance() {
        if (instance == null) {
            synchronized (SingletonLazy.class) {
                if (instance == null) {
                    return new SingletonLazy();
                }
            }

        }
        return instance;
    }
}
