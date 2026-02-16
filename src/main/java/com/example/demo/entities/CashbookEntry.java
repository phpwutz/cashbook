package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CashbookEntry {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;
    
    private int calyear;
    private int calmonth;
    private int calday;
    
    private String description;
    
    private int amountIn;
    private int amountOut;
}
