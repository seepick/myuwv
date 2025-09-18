package com.github.seepick.myuwv.controller;

import com.github.seepick.myuwv.model.PersonDto;
import com.github.seepick.myuwv.model.PersonUtil;
import com.github.seepick.myuwv.service.PersonService;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/persons", produces = "application/json")
@Log
public class PersonController {

    private final PersonService service;

    @Autowired
    public PersonController(PersonService service) {
        this.service = service;
    }

    private final List<PersonDto> persons = Arrays.asList(
            new PersonDto(1, "Foo", 18),
            new PersonDto(2, "Bar", 21)
    );

    @GetMapping
    public List<PersonDto> getAll() {
        log.info("GET /persons");
        return persons;
    }

    @GetMapping("/{id}")
    public Optional<PersonDto> getSingle(@PathVariable("id") long searchIdParam) {
        log.info("GET /persons/{id}");
        // TODO boot smart enough to produce 404 if optional.absent?
        return persons.stream().filter(p -> p.id() == searchIdParam).findFirst();
    }

    @GetMapping("/repo")
    public List<PersonDto> getAllFromRepo() {
        log.info("GET /persons/repo");
        return service.findAll().stream().map(PersonUtil::domainToDto).toList();
    }
}
