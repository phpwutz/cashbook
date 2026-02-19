package com.example.demo.controllers;

import java.util.List;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.CashbookDto;
import com.example.demo.dto.CreateCashbookDto;
import com.example.demo.entities.Cashbook;
import com.example.demo.entities.Currency;
import com.example.demo.repositories.CashbookRepository;
import com.example.demo.repositories.CurrencyRepository;

@RestController
public class CashbookController {
	@Autowired
	private CashbookRepository cashbookRepository;

	@Autowired
	private CurrencyRepository currencyRepository;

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
}
