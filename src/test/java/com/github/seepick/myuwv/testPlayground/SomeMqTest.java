package com.github.seepick.myuwv.testPlayground;

import com.github.seepick.myuwv.testInfra.TestcontainersConfig;
import com.github.seepick.myuwv.mq.MqConfig;
import com.github.seepick.myuwv.mq.Receiver;
import lombok.val;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfig.class)
@EnabledIfSystemProperty(named = "spring.profiles.active", matches = "docker")
public class SomeMqTest {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private Receiver receiver;

    @Test
    void whenSendMessage_thenReceiverReceivedIt() throws InterruptedException {
        val routingKey = "foo.bar.baz"; // defined as: "foo.bar.#"
        val message = "Test saying hello.";
        rabbitTemplate.convertAndSend(MqConfig.topicExchangeName, routingKey, message);
        receiver.getLatch().await(10000, TimeUnit.MILLISECONDS);
        assertThat(receiver.getMessages()).containsExactlyInAnyOrder(message);
    }
}
