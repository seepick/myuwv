package com.github.seepick.myuwv.testDomain;

import com.github.seepick.myuwv.model.NewPersonRequest;
import com.github.seepick.myuwv.model.Person;
import com.github.seepick.myuwv.service.PersonService;
import lombok.extern.java.Log;
import lombok.val;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Log
public class InMemoryPersonService implements PersonService {

    private final List<Person> persons = new LinkedList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    @Override
    public List<Person> findAll() {
        log.info("findAll()");
        return persons;
    }

    @Override
    public Optional<Person> findPersonById(Long id) {
        log.info("findPersonById(id=" + id + ")");
        return persons.stream().filter(p -> p.id() == id).findFirst();
    }

    @Override
    public Person create(NewPersonRequest personRequest) {
        log.info("create(personRequest="+personRequest+")");
        val person = new Person(idCounter.getAndIncrement(), personRequest.name(), personRequest.age());
        persons.add(person);
        return person;
    }
}
