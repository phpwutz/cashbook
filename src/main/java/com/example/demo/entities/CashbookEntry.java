package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CashbookEntry {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "cashbook_id")
	private Cashbook cashbook;

	private int calyear;
	
	private int calmonth;
	
	private int calday;
	
	private String description;
	
	private int amountIn;
	
	private int amountOut;

	public Cashbook getCashbook() {
		return cashbook;
	}

	public void setCashbook(Cashbook cashbook) {
		this.cashbook = cashbook;
	}

	public int getCalyear() {
		return calyear;
	}

	public void setCalyear(int calyear) {
		this.calyear = calyear;
	}

	public int getCalmonth() {
		return calmonth;
	}

	public void setCalmonth(int calmonth) {
		this.calmonth = calmonth;
	}

	public int getCalday() {
		return calday;
	}

	public void setCalday(int calday) {
		this.calday = calday;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getAmountIn() {
		return amountIn;
	}

	public void setAmountIn(int amountIn) {
		this.amountIn = amountIn;
	}

	public int getAmountOut() {
		return amountOut;
	}

	public void setAmountOut(int amountOut) {
		this.amountOut = amountOut;
	}

	public Long getId() {
		return id;
	}

}
