package com.github.seepick.myuwv.testPlayground;

import com.github.seepick.myuwv.MyUwvApplication;
import com.github.seepick.myuwv.testInfra.KarateUtil;
import com.intuit.karate.junit5.Karate;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT, classes = {MyUwvApplication.class})
class SomeKarateTest {

    @Karate.Test
    Karate sampleTest() {
        return KarateUtil.run("testPlayground/karate.feature");
    }

}
