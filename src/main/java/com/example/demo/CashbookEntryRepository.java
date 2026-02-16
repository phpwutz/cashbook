package com.example.demo;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "cashbookentries", path = "cashbookentries")
public interface CashbookEntryRepository
		extends PagingAndSortingRepository<CashbookEntry, Long>, CrudRepository<CashbookEntry, Long> {

	List<CashbookEntry> findByCalyear(@Param("year") int year);

}
