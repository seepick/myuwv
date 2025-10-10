package com.github.seepick.myuwv.integrationTest;

import com.github.seepick.myuwv.MyUwvApplication;
import com.github.seepick.myuwv.testInfra.KarateUtil;
import com.intuit.karate.junit5.Karate;
import lombok.extern.java.Log;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT,
        classes = {MyUwvApplication.class}
)
@DirtiesContext
@Log
public class PersonKarateIntegrationTest {

    // TODO offer additional endpoints to manipulate data

    @Karate.Test
    Karate person() {
        return KarateUtil.run("integrationTest/person.feature");
    }
}
