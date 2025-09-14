package com.github.seepick.myuwv;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.EnabledIf;

// requires docker to already run locally
@Import(TestcontainersConfiguration.class)
@SpringBootTest
// ./mvnw test -Dspring.profiles.active=docker
@EnabledIfSystemProperty(named = "spring.profiles.active", matches = "docker")
// TODO there must be a cleaner way to do this...
//@EnabledIf(value = "#{'${spring.profiles.active}' == 'docker'}", loadContext = true)
//@ActiveProfiles("docker")
//@EnabledIf(value = "#{environment.getActiveProfiles()[0] == 'docker'}", loadContext = true)
class MyUwvApplicationTests {

	@Test
	// @DisabledIf("isProfileActive")
	void givenDockerIsRunning_whenStartupAppContext_thenApplicationStartsUpSuccessfully() {
	}

}
