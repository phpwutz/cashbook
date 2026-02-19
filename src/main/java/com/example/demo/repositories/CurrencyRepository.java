package com.example.demo.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.demo.entities.Cashbook;
import com.example.demo.entities.Currency;

//@RepositoryRestResource(collectionResourceRel = "currencies", path = "currencies")
public interface CurrencyRepository
		extends PagingAndSortingRepository<Currency, Long>, CrudRepository<Currency, Long> {

	Optional<Currency> findById(@Param("id") Long id);

}
