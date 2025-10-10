package com.github.seepick.myuwv.controller;

import com.github.seepick.myuwv.testDomain.InMemoryPersonService;
import com.github.seepick.myuwv.testInfra.KarateUtil;
import com.github.seepick.myuwv.MyUwvApplication;
import com.github.seepick.myuwv.service.PersonService;
import com.intuit.karate.junit5.Karate;
import lombok.extern.java.Log;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT,
        classes = {MyUwvApplication.class, PersonKarateTest.ProfileTestConfig.class}
)
@DirtiesContext
@Log
public class PersonKarateTest {

    @TestConfiguration
    static class ProfileTestConfig {
        @Primary
        @Bean
        public PersonService inMemoryPersonService() {
            log.info("returning InMemoryPersonService for tests...");
            return new InMemoryPersonService();
        }
    }

    @Karate.Test
    Karate controllerPerson() {
        return KarateUtil.run("controller/person.feature");
    }
}
