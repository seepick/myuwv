package com.github.seepick.myuwv.testPlayground;

import com.github.seepick.myuwv.MyUwvApplication;
import com.github.seepick.myuwv.testInfra.KarateUtil;
import com.intuit.karate.junit5.Karate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT, classes = {MyUwvApplication.class})
@DirtiesContext
class SomeKarateTest {

    // mvn test -Dtest=SomeKarateTest#sampleTest
    // mvn test "-Dkarate.options=--tags ~@skipme classpath:demo/cats/cats.feature" -Dtest=DemoTestParallel
    @Karate.Test
    Karate sampleTest() {
        return KarateUtil.run("testPlayground/karate.feature");
    }

//    @Karate.Test
//    Karate several() {
////        Karate.run("sample").relativeTo(getClass());
//        return KarateUtil.run("testPlayground/karate.feature")
//                .tags("@fast")
//                .karateEnv("e2e")
//                .systemProperty("prop", "foo")
//                .debugMode(true)
//                .timeoutMinutes(1)
//
//                .parallel(3) // returns Result
//    }

}
