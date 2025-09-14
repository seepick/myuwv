package com.github.seepick.myuwv.lombok;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
import lombok.val;

/*

https://projectlombok.org/features/Data
- shortcut for:
    - @RequiredArgsConstructor
    - @Getter on all fields
    - @Setter on all non-final fields
    - @ToString
    - @EqualsAndHashCode

 */

public class DataClassDemo {
    public static void main(String[] args) {
        System.out.println("lombok data...");
        val data = new DataClass(12);
        data.setName("foobar");
        System.out.println("data: " + data);
    }
}


// TODO lombok!
@Data // (staticConstructor="of")
class DataClass {
    final int age;
    @Setter(AccessLevel.PACKAGE)
    String name;
}
