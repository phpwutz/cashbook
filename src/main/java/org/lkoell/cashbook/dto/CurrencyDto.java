package org.lkoell.cashbook.dto;

import org.lkoell.cashbook.entities.Currency;

public class CurrencyDto {

	public Long id;

	public String iso4217Name;
	public Integer divisor;

	public static CurrencyDto fromEntity(Currency ce) {
		CurrencyDto cedto = new CurrencyDto();
		cedto.id = ce.getId();
		cedto.iso4217Name = ce.getIso4217Name();
		cedto.divisor = ce.getDivisor();
		return cedto;
	}
}
