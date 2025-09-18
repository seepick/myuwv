package com.github.seepick.myuwv.javaNews.functional;

import lombok.val;

/*
https://www.baeldung.com/java-8-lambda-expressions-tips

https://www.geeksforgeeks.org/java/java-functional-interfaces/
* Runnable, Comparable, ActionListener, Callable
* Consumer, Predicate, Function, Supplier
* BiConsumer, BiPredicate, BiFunction, UnaryOperator, BinaryOperator
 */

public class FunctionalInterfaces {
    public static void main(String[] args) {
        Funny interfacedLambda = (x, y) -> x + y;

        // Funny dontSpecificParameterTypes = (int x, int y) -> x + y; // type inference will do the job

        // instead of:
//        Funny pleaseDontDoAnonymousInnerClassAnymore = new Funny() {
//            @Override
//            public int add(int number1, int number2) {
//                return number1 + number2;
//            }
//        };
        val result = doYourThing(22, interfacedLambda);
        System.out.println("result: " + result);

        SingleParamFun foo = x -> System.out.println(x);
        // don't do use parentheses for single param: SingleParamFun foo = (x) -> x;
        // or better: SingleParamFun foo = System.out::println;

    }

    static int doYourThing(int number, Funny funny) {
        return funny.add(20, number);
    }
}

@FunctionalInterface
interface SingleParamFun {
    void foo(int param);
}

/*
for @FunctionalInterface compiler will check:
- it's an interface (not annotation/enum/class)
- is a proper functional interface (SAM)
 */
@FunctionalInterface
interface Funny {
    int add(int number1, int number2);
}
// Functional interfaces can be extended by other functional interfaces if their abstract methods have the same signature


// https://docs.oracle.com/javase/tutorial/java/javaOO/localclasses.html
class EffectivelyFinalExample {
    public void method() {
        // this is EFFECTIVELY FINAL: a compiler treats every variable as final as long as it is assigned only once
        int localVariable = 21;
        // localVariable = 22; // if we would do this, it's not effectively final anymore, and not accessible in the lambda expression
        Funny foo = (x, y) -> {
//            int localVariable = x; // already defined in the scope
            return localVariable;
        };
    }

}
