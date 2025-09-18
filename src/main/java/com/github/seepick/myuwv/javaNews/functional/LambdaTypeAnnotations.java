package com.github.seepick.myuwv.javaNews.functional;

import lombok.val;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.AnnotatedType;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

// https://stackoverflow.com/questions/22375891/annotating-the-functional-interface-of-a-lambda-expression

public class LambdaTypeAnnotations {
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE_USE)
    public @interface MyTypeAnnotation {
        String value();
    }

    public static void main(String[] args) {
        val greetingNames = Arrays.asList("World!", "Type Annotations!");
        // Class Instance Creation Expression (§15.9) of an anonymous type
        testTypeAnnotation(greetingNames, new @MyTypeAnnotation("Hello ") Consumer<>() {
            @Override
            public void accept(String str) {
                System.out.println(str);
            }
        });
        // prints:
        // Hello World!
        // Hello Type Annotations!

        // annotating the parameter does NOT work for lambda expressions!
        // testTypeAnnotation(greetingNames, (@MyTypeAnnotation("Hello ") String str) ->  System.out.println(str));

        // testTypeAnnotation(greetingNames, @MyTypeAnnotation("Hello ") (p -> System.out.println(p))); // Illegal!

        // testTypeAnnotation(greetingNames,(@MyTypeAnnotation("Hello ") Consumer<String>) (p -> System.out.println(p))); // Legal!
        // but prints:
        // World!
        // Type Annotations!
    }

    public static void testTypeAnnotation(List<String> greetingNames, Consumer<String> consumer){
        MyTypeAnnotation annotation = null;
        for (AnnotatedType consumerInterface : consumer.getClass().getAnnotatedInterfaces()) {
            annotation = consumerInterface.getAnnotation(MyTypeAnnotation.class);
            if (annotation != null) { // try to find the annotation on the passed lambda
                break;
            }
        }
        for (String greetingName : greetingNames) {
            if (annotation != null) {
                System.out.print(annotation.value()); // print the "Hello " part
            }
            consumer.accept(greetingName);
        }
    }
}
/*
class MyClass implements Consumer<String>{
    @Override
    public void accept(String str) {
        System.out.println(str);
    }
}
Consumer<String> c = new @MyTypeAnnotation("Hello ") MyClass(){ };
MyTypeAnnotation a = c.getClass().getAnnotatedSuperclass().getAnnotation(MyTypeAnnotation.class);
 */
