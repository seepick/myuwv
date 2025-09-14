package com.github.seepick.myuwv.lombok;

import lombok.Getter;
import lombok.extern.java.Log;
import org.springframework.stereotype.Service;

@Service
@Log
public class LombokSample {

    @Getter
    private final String lombokProperty = "Foobar";

    public LombokSample() {
        log.info("created");
    }
}
