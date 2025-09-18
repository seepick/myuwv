package com.github.seepick.myuwv;

import com.intuit.karate.junit5.Karate;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT, classes = {MyUwvApplication.class})
class KarateTests {

    @Karate.Test
    Karate sampleTest() {
        return run("sample.feature");
    }

    @Karate.Test
    Karate controllerPing() {
        return run("controller/ping.feature");
    }

    @Karate.Test
    Karate controllerPerson() {
        return run("controller/person.feature");
    }

    @Karate.Test
    Karate controllerError() {
        return run("controller/error.feature");
    }

    private Karate run(String relativePath) {
        return Karate.run("classpath:com/github/seepick/myuwv/" + relativePath);
    }

}
