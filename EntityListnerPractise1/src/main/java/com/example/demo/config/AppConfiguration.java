package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfiguration {

	
	@Bean(name="auditorAwareRef")
	public AuditorAware<String> createAuditor()
	{
		return new ApplicationAuditor();
	}
}
