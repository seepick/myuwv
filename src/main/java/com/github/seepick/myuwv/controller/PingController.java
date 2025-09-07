package com.github.seepick.myuwv.controller;

import lombok.extern.java.Log;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ping")
@Log
public class PingController {

    @GetMapping(produces = "application/txt")
    public String getPing() {
        log.info("GET /ping");
        return "pong";
    }
}
