package com.example.demo;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "cashbooks", path = "cashbooks")
public interface CashbookRepository
		extends PagingAndSortingRepository<Cashbook, Long>, CrudRepository<Cashbook, Long> {

	List<Cashbook> findByName(@Param("name") String name);

}
