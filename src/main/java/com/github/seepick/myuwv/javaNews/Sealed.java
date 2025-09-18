package com.github.seepick.myuwv.javaNews;

/*

https://openjdk.org/jeps/409
- introduced with java 17
- control hierarchy, if code reuse is not our goal; to domain model instead
- similar (yet different) than kotlin's sealed (even pattern matching/smart-cast-like is supported)
- sub types must be either of: sealed, non-sealed, and permits

- https://www.baeldung.com/java-sealed-classes-interfaces
 */

public class Sealed {
    public static void main(String[] args) {
        MySealed seal1 = new SubSeal1();
        MySealed seal2 = new SubSeal2();
        MySealed subSeal3 = new SubSubSeal3();
    }
}

// without permits, can't implement me
sealed interface MySealed permits SubSeal1, SubSeal2, SubSeal3 {

}
// must be sealed, non-sealed, or final
final class SubSeal1 implements MySealed {
    Object specificToSubSeal1;
}
non-sealed class SubSeal2 implements MySealed {}
class Something extends SubSeal2 {} // although MySealed is sealed, through the non-sealed subtype, it is basically open again
sealed class SubSeal3 implements MySealed {} // TODO doesn't need `permit` here?!

final class SubSubSeal3 extends SubSeal3 {}
