package org.lkoell.cashbook.dto;

import org.lkoell.cashbook.entities.CashbookEntry;

public class CashbookEntryDto {
	public Long id;
	public Long cashbook_id;

	public int calyear;
	public int calmonth;
	public int calday;

	public String description;

	public int amountIn;
	public int amountOut;

	public static CashbookEntryDto fromEntity(CashbookEntry ce) {
		CashbookEntryDto cedto = new CashbookEntryDto();
		cedto.id= ce.getId();
		cedto.amountIn = ce.getAmountIn();
		cedto.amountOut = ce.getAmountOut();
		cedto.calday = ce.getCalday();
		cedto.calmonth = ce.getCalmonth();
		cedto.calyear = ce.getCalyear();
		cedto.description = ce.getDescription();
		cedto.cashbook_id = ce.getCashbook().getId();
		return cedto;	
	}
}
