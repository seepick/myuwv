package com.github.seepick.myuwv.controller;

import lombok.extern.java.Log;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/hello")
@Log
public class HelloController {

    @GetMapping(produces = "application/txt")
    public String sayHello(@RequestParam(value = "name") Optional<String> paramName) {
        log.info("GET /hello?name=" + paramName);
        return String.format("Hello %s!", paramName.orElseGet(() -> "world"));
    }
}
