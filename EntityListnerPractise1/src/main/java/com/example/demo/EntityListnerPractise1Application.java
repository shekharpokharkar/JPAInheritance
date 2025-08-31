package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef="auditorAwareRef")
@EnableTransactionManagement
public class EntityListnerPractise1Application {

	public static void main(String[] args) {
		SpringApplication.run(EntityListnerPractise1Application.class, args);
	}

}
