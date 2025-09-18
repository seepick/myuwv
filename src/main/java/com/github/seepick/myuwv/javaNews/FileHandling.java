package com.github.seepick.myuwv.javaNews;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/*

- since Java 11

 */
public class FileHandling {
    public static void main(String[] args) throws IOException {
        Path path = Files.createTempFile("prefix", "suffix");
        Files.writeString(path, "some content");
        Files.readString(path);
    }
}
