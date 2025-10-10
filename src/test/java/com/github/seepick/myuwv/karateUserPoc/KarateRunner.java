package com.github.seepick.myuwv.karateUserPoc;

import com.github.seepick.myuwv.MyUwvApplication;
import com.github.seepick.myuwv.testInfra.KarateUtil;
import com.intuit.karate.junit5.Karate;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT, classes = {MyUwvApplication.class})
class KarateRunner {

    @Karate.Test
    Karate sampleTest() {
        return KarateUtil.run("karateUserPoc/test.feature");
    }

}
