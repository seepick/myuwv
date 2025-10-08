package com.github.seepick.myuwv;

import com.github.seepick.myuwv.testInfra.TestcontainersConfig;
import org.springframework.boot.SpringApplication;

public class LocalDevApplication {

	public static void main(String[] args) {
		SpringApplication.from(MyUwvApplication::main)
				.withAdditionalProfiles("dev")
				.with(TestcontainersConfig.class)
				.run(args);
	}

}
