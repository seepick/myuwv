package com.github.seepick.myuwv.javaNews;

public class Compiler {
    static void better_NPE_messages() {
        /*
        -XX:+ShowCodeDetailsInExceptionMessages
        student.getAddress().getCity().toLowerCase();
        Cannot invoke "String.toLowerCase()" because the return value of "com.baeldung.java8to17.Address.getCity()" is null
         */
    }


    static void compile_and_run_combined() { // since java11
        /*
        $ javac HelloWorld.java
        $ java HelloWorld
        Hello Java 8!

        $ java HelloWorld.java
        Hello Java 11!
         */
    }
}
