package com.github.seepick.myuwv.javaNews;

/*

Floating Point calculations:
https://openjdk.org/jeps/306

due to hardware heating issues, it became optional in JDK 1.2
today, as the hardwares has evolved and those heating issues are fixed
default floating-point semantics have been changed to consistently strict

 */
public class Strictfp {
    // https://howtodoinjava.com/java/keywords/strictfp-modifier/
    public static void main(String[] args) {
        problemDemonstration();
    }

    static void problemDemonstration() {
        double x = 5.899999;
        double y = 13.888345;
        double z = 14.463534545;

        double m1 = (x * y) * z;   // 1185.1596894396725
        double m2 = (x * (y * z)); // 1185.1596894396728

        System.out.println(m1 == m2);  // false
        // due to the: round to the nearest policy
    }
}
