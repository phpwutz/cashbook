package com.example.demo.dto;

import com.example.demo.entities.Cashbook;

import jakarta.persistence.Entity;

public class CashbookDto {

	public Long id;

	public String name;

	public static CashbookDto fromEntity(Cashbook ce) {
		CashbookDto cedto = new CashbookDto();
		cedto.id = ce.getId();
		cedto.name = ce.getName();
		return cedto;
	}
}
