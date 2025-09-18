package com.github.seepick.myuwv.javaNews;

import java.util.Arrays;
import java.util.List;

public class Collections {
    public static void main(String[] args) {
        List<String> sampleList = Arrays.asList("Java", "Kotlin");
        String[] sampleArray = sampleList.toArray(String[]::new);


    }
    static void unmodifiable_collections() {
        /*

        List/Map/Set.copyOf() otherwise: UnsupportedOperationException
        Collectors.toUnmodifiableXxx()

         */
    }
}
