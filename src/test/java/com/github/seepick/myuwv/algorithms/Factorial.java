package com.github.seepick.myuwv.algorithms;

import com.google.common.collect.ImmutableMap;

import static org.assertj.core.api.Assertions.assertThat;

public class Factorial {
    public static void main(String[] args) {
        ImmutableMap.<Integer, Integer>builder()
                .put(0, 1)
                .put(1, 1)
                .put(2, 2)
                .put(3, 6)
                .put(4, 24)
                .put(5, 120)
                .build().forEach(
                        (request, expected) -> assertThat(factOf(request)).isEqualTo(expected)
                );
        System.out.println("All tests green!");
    }

    static int factOf(int request) {
        if (request < 0) {
            throw new IllegalArgumentException("Invalid factorial request number! Must be >= 0 but was: " + request);
        }
        int result = 1;
        for (int i = 1; i <= request; i++) {
            result *= i;
        }
        return result;
    }
}
