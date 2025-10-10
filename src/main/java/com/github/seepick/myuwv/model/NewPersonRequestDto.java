package com.github.seepick.myuwv.model;

public record NewPersonRequestDto(String name, int age) {
}
/*
or with lombok:
@AllArgsConstructor
@NoArgsConstructor
@Data
public class NewPersonRequestDto {
    private String name;
    private int age;
}
 */
