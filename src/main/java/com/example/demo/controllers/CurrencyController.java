package com.example.demo.controllers;

import java.util.List;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.CreateCurrencyDto;
import com.example.demo.dto.CurrencyDto;
import com.example.demo.entities.Currency;
import com.example.demo.repositories.CurrencyRepository;

@RestController
public class CurrencyController {

	@Autowired
	private CurrencyRepository currencyRepository;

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
}
