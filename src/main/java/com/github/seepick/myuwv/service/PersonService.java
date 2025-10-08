package com.github.seepick.myuwv.service;

import com.github.seepick.myuwv.model.NewPersonRequest;
import com.github.seepick.myuwv.model.Person;

import java.util.List;
import java.util.Optional;

public interface PersonService {
    List<Person> findAll();
    Optional<Person> findPersonById(Long id);
    Person create(NewPersonRequest personRequest);
}
