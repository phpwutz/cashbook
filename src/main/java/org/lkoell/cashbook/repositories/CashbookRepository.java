package org.lkoell.cashbook.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.lkoell.cashbook.entities.Cashbook;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface CashbookRepository
		extends PagingAndSortingRepository<Cashbook, Long>, CrudRepository<Cashbook, Long> {

	List<Cashbook> findByName(@Param("name") String name);
	Optional<Cashbook> findById(@Param("id") Long id);

}
