package org.lkoell.cashbook.repositories;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.lkoell.cashbook.entities.Cashbook;
import org.lkoell.cashbook.entities.CashbookEntry;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface CashbookEntryRepository
		extends PagingAndSortingRepository<CashbookEntry, Long>, CrudRepository<CashbookEntry, Long> {

	List<CashbookEntry> findByCalyear(@Param("year") int year);
	List<CashbookEntry> findByCashbook(@Param("id") Cashbook cashbook);

}
