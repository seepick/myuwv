package com.github.seepick.myuwv.algorithms;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static com.github.seepick.myuwv.algorithms.FibonacciCalculator.*;
import static org.assertj.core.api.Assertions.assertThat;

// https://www.baeldung.com/java-fibonacci
class FibonacciCalculator {

    // S(n) = S(n-1) + S(n-2), with S(0) = 0 and S(1) = 1
    static int calculateRecursively(int request) {
        if (request == 1 || request == 0) {
            return request;
        }
        return calculateRecursively(request - 1) + calculateRecursively(request - 2);
    }

    static int calculateIteratively(int request) {
        if (request == 1 || request == 0) {
            return request;
        }
        int previousResult = 0;
        int result = 1;
        for (int i = 2; i <= request; i++) {
            int temp = previousResult + result;
            previousResult = result;
            result = temp;
        }
        return result;
    }

    static int calculateWithBinet(int n) {
        double squareRootOf5 = Math.sqrt(5);
        double phi = (1 + squareRootOf5) / 2;
        return (int) ((Math.pow(phi, n) - Math.pow(-phi, -n)) / squareRootOf5);
    }
}

class FibonacciTest {

    static Stream<Arguments> provideFibonacciRequestAndResult() {
        return Stream.of(
                Arguments.of(0, 0),
                Arguments.of(1, 1),
                Arguments.of(2, 1),
                Arguments.of(3, 2),
                Arguments.of(4, 3),
                Arguments.of(5, 5),
                Arguments.of(6, 8),
                Arguments.of(7, 13),
                Arguments.of(8, 21),
                Arguments.of(9, 34),
                Arguments.of(10, 55)
        );
    }

    @ParameterizedTest
    @MethodSource("provideFibonacciRequestAndResult")
//    @CsvSource({"0,0", "1,1", "2,1", "3,2", "4,3", "5,5", "6,8", "7,13", "8,21", "9,34", "10,55"})
    void testFibonacciRecursive(int request, int expected) {
        assertThat(calculateRecursively(request)).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("provideFibonacciRequestAndResult")
    void testFibonacciIterative(int request, int expected) {
        assertThat(calculateIteratively(request)).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("provideFibonacciRequestAndResult")
    void testFibonacciBinet(int request, int expected) {
        assertThat(calculateWithBinet(request)).isEqualTo(expected);
    }

}
