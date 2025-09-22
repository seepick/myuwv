package com.github.seepick.myuwv.mq;

import lombok.extern.java.Log;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.rabbit.listener.adapter.MessageListenerAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;


/*

https://spring.io/guides/gs/messaging-rabbitmq
https://medium.com/@AlexanderObregon/how-to-integrate-spring-boot-with-rabbitmq-for-message-queuing-c18cdc77286d

* Spring AMQP’s RabbitTemplate is handy.
* Still need to:
    * Configure a message listener container.
    * Declare the queue, the exchange, and the binding between them.
    * Configure a component to send some messages to test the listener.

spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest

*/

@Configuration
@Log
@Profile("Docker")
public class MqConfig {

    public static final String topicExchangeName = "my-topic";

    static final String queueName = "my-queue";

    {
        log.info("Configuring message queue (hopefully docker is running)...");
    }

    @Bean
    Queue queue() {
        return new Queue(queueName, false);
    }

    @Bean
    TopicExchange exchange() {
        return new TopicExchange(topicExchangeName);
    }

    @Bean
    Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("foo.bar.#");
    }

    @Bean
    MessageListenerAdapter listenerAdapter(Receiver receiver) {
        // defaultListenerMethod is some reflective lookup!
        return new MessageListenerAdapter(receiver, "receiveMessage");
    }

    @Bean
    SimpleMessageListenerContainer container(ConnectionFactory connectionFactory,
                                             MessageListenerAdapter listenerAdapter) {
        SimpleMessageListenerContainer container = new SimpleMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        container.setQueueNames(queueName);
        container.setMessageListener(listenerAdapter);
        return container;
    }

    /* ... to send JSON over the wire:
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
     */
}
