package com.github.seepick.myuwv.javaNews;

import java.util.Arrays;
import java.util.List;

public class Streams {
    public static void main(String[] args) {
        List<String> integersAsString = Arrays.asList("1", "2", "3");
        // Stream.toList() ... added with Java 16; finally! no more cumbersome: .collect(Collectors.toList());
        List<Integer> ints = integersAsString.stream().map(Integer::parseInt).toList();

    }
}
