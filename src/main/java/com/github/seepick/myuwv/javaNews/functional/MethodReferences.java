package com.github.seepick.myuwv.javaNews.functional;

import lombok.val;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

/*
understand lambda expressions and functional interfaces first...

https://www.baeldung.com/java-method-references
https://docs.oracle.com/javase/tutorial/java/javaOO/methodreferences.html

* Method references are a special type of lambda expression
* four types:
  1 Static methods
  2 Instance methods of particular objects
  3 Instance methods of an arbitrary object of a particular type
  4 Constructor
* benefits:
    * more readable; removes the burden of parameter passing
    * more functional (streams/collections)
* limitations with parameter-number (varargs might help)


 */
public class MethodReferences {
    public static void main(String[] args) {
        Stream.of("hello", "world")
                .map(StringUtils::capitalize)
                .forEach(System.out::println);

        constructor();
    }

    static void staticMethods() {
        val words = Arrays.asList("hello", "world");
        words.forEach(word -> StringUtils.capitalize(word)); // oldschool
        words.forEach(StringUtils::capitalize); // with method reference

        // val fun: (String) -> String = ...
        Function<String, String> fun1 = StringUtils::capitalize;
        Function<String, String> fun2 = s -> s.toUpperCase() + " ";
    }

    static void instanceMethods() {
        val words = Arrays.asList("hello", "world");
        val comparator = new MyCompartor();
        words.stream().sorted((a, b) -> comparator.compare(a, b)); // oldschool
        words.stream().sorted(comparator::compare); // with method reference
    }

    static class MyCompartor implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            return o1.compareToIgnoreCase(o2);
        }
    }

    static void particularInstanceMethods() {
        val numbers = Arrays.asList(5, 3, 50);
        numbers.stream().sorted((a, b) -> a.compareTo(b));
        numbers.stream().sorted(Integer::compareTo);
    }

    static void constructor() {
        val words = Arrays.asList("hello", "world");
        words.stream().map(w -> new WordWrap(w)).toArray();
        words.stream().map(WordWrap::new).toArray(WordWrap[]::new);


        String string = new Random().ints(97, 122 + 1)
                .limit(7)
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();
        System.out.println(string);
    }

    static record WordWrap(String word) {}
}
