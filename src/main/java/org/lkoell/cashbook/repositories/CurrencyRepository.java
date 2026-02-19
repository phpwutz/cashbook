package org.lkoell.cashbook.repositories;

import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.lkoell.cashbook.entities.Currency;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface CurrencyRepository
		extends PagingAndSortingRepository<Currency, Long>, CrudRepository<Currency, Long> {

	Optional<Currency> findById(@Param("id") Long id);

}
