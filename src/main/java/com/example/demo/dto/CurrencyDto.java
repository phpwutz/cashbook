package com.example.demo.dto;

import com.example.demo.entities.Currency;

public class CurrencyDto {

	public Long id;

	private String iso4217Name;
	public Integer divisor;

	public static CurrencyDto fromEntity(Currency ce) {
		CurrencyDto cedto = new CurrencyDto();
		cedto.id = ce.getId();
		cedto.iso4217Name = ce.getIso4217Name();
		cedto.divisor = ce.getDivisor();
		return cedto;
	}
}
