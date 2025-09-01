package com.github.seepick.myuwv.junit;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SomeTest {
    @Test
    public void foo() {
        System.out.println("Test running");
        assertEquals(42, 21 + 21);
    }
    @Test
    @Disabled("for demonstration purposes")
    public void bar() {
    }
}
