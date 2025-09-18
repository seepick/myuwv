package com.github.seepick.myuwv.model;


import lombok.experimental.UtilityClass;

@UtilityClass
public class PersonUtil {

    public Person dboToDomain(PersonDbo dbo) {
        return new Person(dbo.getId(), dbo.getName(), dbo.getAge());
    }

    public PersonDto domainToDto(Person domain) {
        return new PersonDto(domain.id(), domain.name(), domain.age());
    }
}
