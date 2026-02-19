package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.CashbookEntryDto;
import com.example.demo.dto.CreateCashbookEntryDto;
import com.example.demo.entities.Cashbook;
import com.example.demo.entities.CashbookEntry;
import com.example.demo.repositories.CashbookEntryRepository;
import com.example.demo.repositories.CashbookRepository;
import validator.CashbookEntryValidator;

@RestController
public class CashbookEntryController {

	@Autowired
	private CashbookEntryRepository cashbookEntryRepository;

	@Autowired
	private CashbookRepository cashbookRepository;

	@Autowired
	private CashbookEntryValidator cashbookEntryValidator;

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
}
