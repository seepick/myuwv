package com.github.seepick.myuwv.junit;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SomeTest {

    @Test
    public void givenPreparation_whenExecution_thenExpectation() {
        System.out.println("Test running");
        assertThat(21 + 21).isEqualTo(42);
    }

    @Test
    @Disabled("for demonstration purposes")
    public void ignoredTestMethod() {
    }
}
