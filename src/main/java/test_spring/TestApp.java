package test_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.lang.reflect.InvocationTargetException;

@SpringBootApplication

public class TestApp {
    public static void main(String[] args) throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {

//       ConfigurableApplicationContext appContext = SpringApplication.run(TestApp.class, args);
//       NewTestComponent bean = (NewTestComponent) appContext.getBean("newTestComponent");
//       System.out.println(bean);

        Context context = new Context();
        CustomService myService = (CustomService)context.getBean("test_spring.CustomService");
        myService.customMethod();
    }
}