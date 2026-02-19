package org.lkoell.cashbook.controllers;

import java.util.Optional;

import org.lkoell.cashbook.dto.CashbookEntryDto;
import org.lkoell.cashbook.dto.CreateCashbookEntryDto;
import org.lkoell.cashbook.entities.Cashbook;
import org.lkoell.cashbook.entities.CashbookEntry;
import org.lkoell.cashbook.repositories.CashbookEntryRepository;
import org.lkoell.cashbook.repositories.CashbookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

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
		Optional<Cashbook> cashbook = cashbookRepository.findById(dto.cashbook_id);
		BeanPropertyBindingResult errors = new BeanPropertyBindingResult(ce, "cashbookentry");

		if (cashbook.isPresent()) {
			ce.setCashbook(cashbook.get());
		} else {
			errors.addError(new FieldError("cashbookentry", // object name
					"cashbook_id", // field name
					dto.cashbook_id, // rejected value
					false, null, null, "Invalid cashbook id" // default message
			));

		}
		ce.setAmountIn(dto.amountIn);
		ce.setAmountOut(dto.amountOut);
		ce.setCalday(dto.calday);
		ce.setCalmonth(dto.calmonth);
		ce.setCalyear(dto.calyear);
		ce.setDescription(dto.description);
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
