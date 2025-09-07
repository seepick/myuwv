package com.github.seepick.myuwv.model;

import java.util.Objects;

// @JsonIgnoreProperties(ignoreUnknown = true)
public record PersonDto(long id, String name, int age) {
    public PersonDto {
        Objects.requireNonNull(name);
    }
}
