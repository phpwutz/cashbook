package org.lkoell.cashbook.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Currency {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	private String iso4217Name;

	private Integer divisor;

	public String getIso4217Name() {
		return iso4217Name;
	}

	public void setIso4217Name(String iso4217Name) {
		this.iso4217Name = iso4217Name;
	}

	public Integer getDivisor() {
		return divisor;
	}

	public void setDivisor(Integer divisor) {
		this.divisor = divisor;
	}

	public Long getId() {
		return id;
	}

}
