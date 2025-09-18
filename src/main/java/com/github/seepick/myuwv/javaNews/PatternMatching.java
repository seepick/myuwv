package com.github.seepick.myuwv.javaNews;

import lombok.val;

// record patterns, pattern matching for switch
public class PatternMatching {
    public static void main(String[] args) {

    }

    static void improvedInstanceofChecking() {
        val object = provide();
        if(object instanceof String s) {
            // basically smart cast by an enhanced instanceOf operator
            System.out.println(s.trim());
        }
    }

    /*
    - https://openjdk.org/jeps/406
    - java 17 has a preview for it; will be released with Java 21...
     */
    void pattern_matching_for_switch() {
//        val object = provide();
//        switch (object) {
//            case String s && (s.contains("x")) ->System.out.println("An X-string");
//            case int i -> System.out.println("Number: " + i);
//            case null -> System.out.println("N/A"); // null safe :)
//            default -> System.out.println("Unknown.");
//        }
    }
//    void switch_expression() {
//        val object = provide();
//        int result = switch(object) {
//            case String s -> 2;
//            default -> 0;
    // `yield`?
//        }
//    }

    static Object provide() {
        return 1;
    }

}
