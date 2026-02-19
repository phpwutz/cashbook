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
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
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

@SpringBootApplication
@RestController
public class DemoApplication {
	@Autowired
	private CashbookRepository cashbookRepository;
	@Autowired
	private CashbookEntryRepository cashbookEntryRepository;

	@Autowired
	private CurrencyRepository currencyRepository;

	@Autowired
	private CashbookEntryValidator cashbookEntryValidator;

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
	public @ResponseBody List<CashbookDto> getCashbooksList() {
		Stream<Cashbook> s = StreamSupport.stream(cashbookRepository.findAll().spliterator(), false);
		return s.map(cb -> {
			return CashbookDto.fromEntity(cb);
		}).toList();
	}

	@GetMapping(path = "/cashbooks/{id}")
	public @ResponseBody CashbookDto getCashbookSingle(@PathVariable Long id) {
		Cashbook cb = cashbookRepository.findById(id).orElseThrow();
		return CashbookDto.fromEntity(cb);
	}

	@PostMapping(path = "/cashbooks/add")
	public @ResponseBody CashbookDto addNewCashbook(@RequestBody CreateCashbookDto dto) {
		Currency currency = currencyRepository.findById(dto.currency_id).orElseThrow();
		Cashbook c = new Cashbook();
		c.setName(dto.name);
		c.setCurrency(currency);
		cashbookRepository.save(c);
		return CashbookDto.fromEntity(c);
	}

	@PostMapping(path = "/currencies/add")
	public @ResponseBody Currency addNewCurrency(@RequestBody CreateCurrencyDto dto) {
		Currency c = new Currency();
		c.setIso4217Name(dto.iso4217Name);
		c.setDivisor(dto.divisor);
		currencyRepository.save(c);
		return c;
	}

	@GetMapping(path = "/currencies/list")
	public @ResponseBody List<CurrencyDto> getCurrenciesList() {
		Stream<Currency> s = StreamSupport.stream(currencyRepository.findAll().spliterator(), false);
		return s.map(cb -> {
			return CurrencyDto.fromEntity(cb);
		}).toList();
	}

	@PostMapping(path = "/cashbooks/{id}/add_entry")
	public @ResponseBody ResponseEntity<?> addEntryToCashbook(@RequestBody CreateCashbookEntryDto dto) {
		CashbookEntry ce = new CashbookEntry();
		Cashbook cashbook = cashbookRepository.findById(dto.cashbook_id).orElseThrow();
		ce.setAmountIn(dto.amountIn);
		ce.setAmountOut(dto.amountOut);
		ce.setCalday(dto.calday);
		ce.setCalmonth(dto.calmonth);
		ce.setCalyear(dto.calyear);
		ce.setDescription(dto.description);
		ce.setCashbook(cashbook);
		BeanPropertyBindingResult errors = new BeanPropertyBindingResult(ce, "cashbookentry");
		cashbookEntryValidator.validate(ce, errors);
		if (errors.hasErrors()) {
			return ResponseEntity.badRequest().body(errors.getAllErrors());
		}
		cashbookEntryRepository.save(ce);
		return ResponseEntity.ok(CashbookEntryDto.fromEntity(ce));
	}

	@GetMapping(path = "/cashbooks/{id}/entries")
	public @ResponseBody Iterable<CashbookEntryDto> getCashbookEntries(@PathVariable Long id) {
		Cashbook cashbook = cashbookRepository.findById(id).orElseThrow();
		return cashbookEntryRepository.findByCashbook(cashbook).stream().map(ce -> {
			return CashbookEntryDto.fromEntity(ce);
		}).toList();

	}

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
}
