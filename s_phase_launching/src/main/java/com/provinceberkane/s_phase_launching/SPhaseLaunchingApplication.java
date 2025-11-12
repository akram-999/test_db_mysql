package com.provinceberkane.s_phase_launching;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SPhaseLaunchingApplication {

	public static void main(String[] args) {
		SpringApplication.run(SPhaseLaunchingApplication.class, args);
	}

}