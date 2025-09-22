package com.github.seepick.myuwv.mq;

import lombok.Getter;
import lombok.extern.java.Log;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

@Component
@Getter
@Log
public class Receiver {

    private CountDownLatch latch = new CountDownLatch(1);
    private List<String> messages = new LinkedList<>();

    // method name is relevant! see MqConfig#listenerAdapter
    public void receiveMessage(String message) {
        log.info("Received message: <" + message + ">");
        latch.countDown();
        messages.add(message);
    }
}
