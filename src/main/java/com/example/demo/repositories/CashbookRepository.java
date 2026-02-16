package com.example.demo.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.demo.entities.Cashbook;

//@RepositoryRestResource(collectionResourceRel = "cashbooks", path = "cashbooks")
public interface CashbookRepository
		extends PagingAndSortingRepository<Cashbook, Long>, CrudRepository<Cashbook, Long> {

	List<Cashbook> findByName(@Param("name") String name);
	Optional<Cashbook> findById(@Param("id") Long id);

}
