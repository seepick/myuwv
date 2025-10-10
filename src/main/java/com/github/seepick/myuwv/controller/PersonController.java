package com.github.seepick.myuwv.controller;

import com.github.seepick.myuwv.model.NewPersonRequest;
import com.github.seepick.myuwv.model.NewPersonRequestDto;
import com.github.seepick.myuwv.model.PersonDto;
import com.github.seepick.myuwv.model.PersonUtil;
import com.github.seepick.myuwv.service.PersonService;
import lombok.extern.java.Log;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

@RestController
@RequestMapping(value = "/person", produces = "application/json")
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
        log.info("GET /person");
        return service.findAll().stream().map(PersonUtil::domainToDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonDto> getSingle(@PathVariable("id") long personSearchId) {
        log.info("GET /person/{id}");
        Optional<PersonDto> person = service.findPersonById(personSearchId).map(PersonUtil::domainToDto);
        return fold(person, p -> ResponseEntity.ok(p), () -> ResponseEntity.notFound().build());
    }

    private static <IN> ResponseEntity<IN> fold(Optional<IN> maybeIn, Function<IN, ResponseEntity<IN>> transformIfPresent, Supplier<ResponseEntity<IN>> supplierIfAbsent) {
        if (maybeIn.isPresent()) {
            return transformIfPresent.apply(maybeIn.get());
        }
        return supplierIfAbsent.get();
    }

    @PostMapping(consumes = "application/json")
    public PersonDto create(@RequestBody NewPersonRequestDto request) {
        log.info("POST /person");
        val person = service.create(new NewPersonRequest(request.name(), request.age()));
        return PersonUtil.domainToDto(person);
    }
}
