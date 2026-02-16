package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.demo.entities.Cashbook;
import com.example.demo.entities.User;

//@RepositoryRestResource(collectionResourceRel = "users", path = "users")
public interface UserRepository
		extends PagingAndSortingRepository<User, Long>, CrudRepository<User, Long> {

	List<Cashbook> findByUsername(@Param("username") String name);

}
