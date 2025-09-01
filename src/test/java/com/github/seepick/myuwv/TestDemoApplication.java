package com.github.seepick.myuwv;

import org.springframework.boot.SpringApplication;

public class TestDemoApplication {

	public static void main(String[] args) {
		SpringApplication.from(MyUwvApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
