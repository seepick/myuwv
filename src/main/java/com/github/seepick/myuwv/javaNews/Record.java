package com.github.seepick.myuwv.javaNews;

import lombok.val;

import java.util.Objects;

/*
https://openjdk.org/jeps/395
- record classes introduced with java 14
- immutable data objects/carriers (DTO)
- the "compact constructor" declares "component fields"
- auto-generation:
    * public "canonical" constructor, private final fields
    * toString/equals/hashCode with all fields
    * getters in non-bean syntax (property like)
    * they call can be "overridden"
- they are final, but otherwise just like regular classes (implement interfaces, generics, annotations)

*/
public class Record {
    public static void main(String[] args) {
        val record1 = new MyRecord("foo", 42);
        val record2 = new MyRecord("foo", 42);

        System.out.println("record1: " + record1); // MyRecord[age=42, name=foo]
        System.out.println("record1 eq record2: " + (record1.equals(record2))); // TODO false ?!
    }
}

record MyRecord(String name, int age) {

    static Object staticFieldsAllowed;
    // Object instanceFieldsNotAllowed;
    //{
    //    System.out.println("instance initializers not allowed");
    //}

    // a compact "class constructor", with implicit signature
    public MyRecord {
        // simple validations
        Objects.requireNonNull(name);
    }

    // overload constructor; but bad design anyway...
    public MyRecord(int age) {
        this("?", age);
    }

    // ... use (named!) static factory methods instead
    public static MyRecord unnamed(int age) {
        return new MyRecord("?", age);
    }
}
