package com.github.seepick.myuwv;

import org.springframework.boot.SpringApplication;

public class LocalDevApplication {

	public static void main(String[] args) {
		SpringApplication.from(MyUwvApplication::main)
				.withAdditionalProfiles("dev")
				.with(TestcontainersConfiguration.class)
				.run(args);
	}

}
