package com.example.demo;

import java.util.List;
import java.util.Optional;
import java.util.Spliterator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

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

import com.example.demo.dto.CashbookDto;
import com.example.demo.dto.CashbookEntryDto;
import com.example.demo.dto.CreateCashbookDto;
import com.example.demo.dto.CreateCashbookEntryDto;
import com.example.demo.dto.CreateCurrencyDto;
import com.example.demo.dto.CurrencyDto;
import com.example.demo.entities.Cashbook;
import com.example.demo.entities.CashbookEntry;
import com.example.demo.entities.Currency;
import com.example.demo.repositories.CashbookEntryRepository;
import com.example.demo.repositories.CashbookRepository;
import com.example.demo.repositories.CurrencyRepository;

import validator.CashbookEntryValidator;

@RestController
public class CashbookEntryController {
	
	
}
