package com.github.seepick.myuwv.java17;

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
