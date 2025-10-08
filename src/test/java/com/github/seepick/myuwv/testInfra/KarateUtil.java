package com.github.seepick.myuwv.testInfra;

import com.intuit.karate.junit5.Karate;
import lombok.experimental.UtilityClass;

@UtilityClass
public class KarateUtil {
    public Karate run(String relativePath) {
        return Karate.run("classpath:com/github/seepick/myuwv/" + relativePath);
    }
}
