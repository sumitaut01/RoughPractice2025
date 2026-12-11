package guicelearning;

import com.google.inject.Inject;
//STEP 2: Create a class that needs HelloService
/**
 * Guice "STEP 2": a class that depends on {@link HelloService}. The
 * {@code @Inject} constructor tells Guice "build me by giving me a HelloService",
 * so no {@code new HelloService()} is written anywhere. No main method; it is
 * instantiated by the injector in {@link Main}.
 */
public class MyApplication {

    private final HelloService helloService;

    @Inject   // ← Tells Guice: "Give me HelloService"
    public MyApplication(HelloService helloService) {
        this.helloService = helloService;
    }

    public void run() {
        helloService.sayHello();
    }
}


//Key point:
//You are NOT writing:
//new HelloService()
//
//Guice will provide it.