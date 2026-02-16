package com.example.demo;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.demo.dto.CreateCashbookDto;
import com.example.demo.entities.Cashbook;
import com.example.demo.repositories.CashbookRepository;


@SpringBootApplication
@RestController
public class DemoApplication {
	@Autowired
	private CashbookRepository cashbookRepository;
	
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/api/**").allowedOrigins("http://localhost:4200");
			}
		};
	}
	
	
	@GetMapping("/hello")
	public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
		return String.format("Hello %s!", name);
	}

	@GetMapping(path = "/cashbooks/list")
	public @ResponseBody Iterable<Cashbook> getCashbooksList() {
		return cashbookRepository.findAll();
	}

	@GetMapping(path = "/cashbooks/{id}")
	public @ResponseBody Optional<Cashbook> getCashbookSingle(@PathVariable Long id) {
		return cashbookRepository.findById(id);
	}
	
	@PostMapping(path = "/cashbooks/add")
	public @ResponseBody Cashbook addNewCashbook(@RequestBody CreateCashbookDto dto) {
		Cashbook c = new Cashbook();
		c.setName(dto.name);
		cashbookRepository.save(c);
		return c;
	}
	

	

	
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
}
