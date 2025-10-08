package com.github.seepick.myuwv.testPlayground;

import lombok.val;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@DirtiesContext
//@ActiveProfiles("test")
public class SomeBootTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void whenRequestingPingEndpoint_thenReturnOkAndPongMessage() throws Exception {
        String url = "http://localhost:" + port + "/ping";
        val response = restTemplate.exchange(new RequestEntity<String>(HttpMethod.GET, new URI(url)), String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat((String) response.getBody()).isEqualTo("pong");
    }
}
