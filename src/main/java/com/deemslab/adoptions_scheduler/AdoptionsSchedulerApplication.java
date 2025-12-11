package com.deemslab.adoptions_scheduler;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.method.MethodToolCallback;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Duration;
import java.time.Instant;

@SpringBootApplication
public class AdoptionsSchedulerApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdoptionsSchedulerApplication.class, args);
	}

	@Bean
	MethodToolCallbackProvider methodToolCallbackProvider(DogAdoptionScheduler scheduler) {
		return MethodToolCallbackProvider
				.builder()
				.toolObjects(scheduler)
				.build();
	}

}
