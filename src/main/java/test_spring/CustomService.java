package test_spring;

import test_spring.Annotations.CustomAnnotation;

@CustomAnnotation
public class CustomService {
    public CustomService(){
        System.out.println("Custom Service");
    }

    public void customMethod() {
        System.out.println("Print from Custom Method");
    }
}
