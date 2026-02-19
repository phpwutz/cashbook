package org.lkoell.cashbook;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import validator.CashbookEntryValidator;

@Configuration
public class AppConfig implements WebMvcConfigurer {
	@Bean
	public CashbookEntryValidator cashbookEntryValidator() {
		return new CashbookEntryValidator();
	}

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/api/**").allowedOrigins("http://localhost:4200");
			}
		};
	}
}