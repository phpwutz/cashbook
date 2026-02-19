package com.example.demo.dto;

import com.example.demo.entities.Cashbook;

import jakarta.persistence.Entity;

public class CashbookDto {

	public Long id;
	public String name;
	public Long currency_id;
	public Integer currency_divisor;
	public String currency_code;

	public CashbookDto(Long id, String name, Long currency, String currency_code, Integer currency_divisor) {
		this.id = id;
		this.name = name;
		this.currency_id = currency;
		this.currency_code = currency_code;
		this.currency_divisor = currency_divisor;
	}

	public static CashbookDto fromEntity(Cashbook ce) {
		CashbookDto cedto = new CashbookDto(ce.getId(), ce.getName(), ce.getCurrency().getId(),
				ce.getCurrency().getIso4217Name(), ce.getCurrency().getDivisor());
		return cedto;
	}
}
