package com.example.demo.config;

import java.util.Optional;

import org.springframework.data.domain.AuditorAware;

public class ApplicationAuditor implements AuditorAware<String> {

	@Override
	public Optional<String> getCurrentAuditor() {
		
		return Optional.of("shekhar");
	}

}
