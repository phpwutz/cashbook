package org.lkoell.cashbook.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Cashbook {
	public Cashbook() {
	}
	public Cashbook(String name, Currency currency) {
		this.name = name;
		this.currency = currency;
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	private String name;

	@ManyToOne()
	@JoinColumn(name = "currency_id")
	private Currency currency;

	public Currency getCurrency() {
		return currency;
	}

	public void setCurrency(Currency currency) {
		this.currency = currency;
	}

	@OneToMany(mappedBy = "cashbook")
	private List<CashbookEntry> entries;

	public List<CashbookEntry> getEntries() {
		return entries;
	}

	public void setEntries(List<CashbookEntry> entries) {
		this.entries = entries;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
