package test_spring;

import test_spring.Annotations.CustomAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public class Context {

    private static Map<String, Object> myBeans = new HashMap<>();

    public Object getBean(String name) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {

        Class<?> aClass = Class.forName(name);

        if(aClass.isAnnotationPresent(CustomAnnotation.class)){
            Constructor<?> constructor = aClass.getConstructor(null);
            Object object = constructor.newInstance(null);
            myBeans.put(name, object);
            return object;
        }
        throw new ClassNotFoundException(String.format("Class with name: %s not found", name));
    }
}
