package com.github.seepick.myuwv.javaNews.functional;

import lombok.val;

import java.util.function.Consumer;
import java.util.function.Function;

/*
https://www.geeksforgeeks.org/java/lambda-expressions-java-8/

* a concise way of instances of functional interfaces
* functional:
    * code as data
    * class independence: define functions without the need of a surrounding class
    * pass and execute (as parameters, execute on demand)
* syntax:
    * argument list/parameters: (int arg1, String arg2)
        * types are optional if they can be inferred; all or nothing (if one, all types must be declared)
        * empty: () -> {}
        * single: x -> {}
        * multiple: (x, y) -> {}
    * arrow token: ->
    * body/logic: { return ...; }
        * optional curly braces for single statement, also "return" can be omitted then

*/
public class LambdaExpressions {
    public static void main(String[] args) {
//        respectScope();
        threading();
    }

    static void simple() {
        // ((int) -> int) genericOp = ... not possible! (as in kotlin is)
        Operation op = (int x) -> {
            // normalFun(); ... can't be invoked here!
            return 2 * x;
        };
        op.operateAndPrint(5);

        // Operation2 op2 = op; // not type compatible, although structurally compatible
    }

    static int instanceVariableIsMutable = 40;

    static void respectScope() {
        // https://www.geeksforgeeks.org/java/java-lambda-expression-variable-capturing-with-examples/
        int capturedLocalVariable = 22;
        Function<Integer, Integer> lambda = (i) -> {
            int value = capturedLocalVariable + i;
            // capturedLocalVariable++; INVALID! must be (effectively) final
            instanceVariableIsMutable += 2; // VALID :)
            return value;
        };
        System.out.println(lambda.apply(20));
    }

    static void threading() {
        val thread = new Thread(() -> {
            System.out.println("Thread '" + Thread.currentThread().getName() + "' is running...");
        });
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

@FunctionalInterface
interface Operation {
    int operate(int x);

    default void operateAndPrint(int x) {
        System.out.println("Operation result: " + operate(x));
    }
}


@FunctionalInterface
interface Operation2 {
    int operate2(int x); // structurally equal
}
