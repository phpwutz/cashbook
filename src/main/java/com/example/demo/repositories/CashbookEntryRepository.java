package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.demo.entities.Cashbook;
import com.example.demo.entities.CashbookEntry;

//@RepositoryRestResource(collectionResourceRel = "cashbookentries", path = "cashbookentries")
public interface CashbookEntryRepository
		extends PagingAndSortingRepository<CashbookEntry, Long>, CrudRepository<CashbookEntry, Long> {

	List<CashbookEntry> findByCalyear(@Param("year") int year);
	List<CashbookEntry> findByCashbook(@Param("id") Cashbook cashbook);

}
