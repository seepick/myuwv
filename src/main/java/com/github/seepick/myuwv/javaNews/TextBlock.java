package com.github.seepick.myuwv.javaNews;

/*

- https://www.baeldung.com/java-text-blocks
- introduced with java 15
- indentation will be automatically trimmed by the compiler (also trailing spaces will be removed)
 */

public class TextBlock {
    public static void main(String[] args) {
        // might be json or SQL (just so that java gets even more stringly typed than it is already anyway...)
        String value = """
                just
                "like"
                kotlin
                """;
        System.out.println(value);
    }
    void moreStringMethods() {
//        assertThat("  ".isBlank());
//        assertThat("Twinkle ".repeat(2)).isEqualTo("Twinkle Twinkle ");
//        assertThat("Format Line".indent(4)).isEqualTo("    Format Line\n"); // indent(-10)
//        assertThat("Line 1 \n Line2".lines()).asList().size().isEqualTo(2);
//        assertThat(" Text with white spaces   ".strip()).isEqualTo("Text with white spaces");
//        assertThat("Car, Bus, Train".transform(s1 ->
        // .reverse()
    }
}
