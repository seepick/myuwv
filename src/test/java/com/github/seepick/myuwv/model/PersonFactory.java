package com.github.seepick.myuwv.model;

import lombok.experimental.UtilityClass;

@UtilityClass
public class PersonFactory {
    public PersonDbo dbo() {
        return new PersonDbo(null, "test1", 42);
    }
}
