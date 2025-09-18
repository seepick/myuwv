package com.github.seepick.myuwv.javaNews;

import lombok.val;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*

https://www.baeldung.com/java-10-local-variable-type-inference
- introduced with java 10
- does NOT work for:
    * non-local variables (fields)
    * lambda expressions: var p = (String s) -> s.length() > 10;
    * array initializer: var arr = { 1, 2, 3 };


 */
public class LocalTypeInferenceVar {
    public static void main(String[] args) {
        final var x = 42; // needs "final", as var = variable
        // x = 84;

        val y = 42; // val = final by default
        // y = 84;

        HashMap<Integer, String> map1 = new HashMap<>(); // good old diamond operator
        var map2 = new HashMap<Integer, String>();

        var list1 = new ArrayList<String>();
        final List<String> betterDowncast = new ArrayList<>();

        var obj = new Object() {};
        // obj = new Object(); // error: Object cannot be converted to <anonymous Object>
    }
}
