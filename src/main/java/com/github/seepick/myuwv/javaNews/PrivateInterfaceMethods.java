package com.github.seepick.myuwv.javaNews;

interface PrivateInterfaceMethods {

    default void doSomethingLengthy() {
        reuseableFromMultipleDefaultMethods();
        // deviation 1
    }

    default void doSomethingElseLengthy() {
        reuseableFromMultipleDefaultMethods();
        // deviation 2
    }

    private void reuseableFromMultipleDefaultMethods() {
        // very long method...
    }
}
