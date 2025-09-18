package com.github.seepick.myuwv.javaNews;

import jakarta.annotation.Nonnull;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Functional {
    public static void main(String[] args) {
        List<String> sampleList = Arrays.asList("Java", "Kotlin");
        String resultString = sampleList.stream()
                .map((@Nonnull var x) -> x.toUpperCase()) // local-variable syntax, for lambda
                .collect(Collectors.joining(", "));
    }
}
