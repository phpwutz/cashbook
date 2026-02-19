package org.lkoell.cashbook.repositories;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.lkoell.cashbook.entities.Cashbook;
import org.lkoell.cashbook.entities.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface UserRepository
		extends PagingAndSortingRepository<User, Long>, CrudRepository<User, Long> {

	List<Cashbook> findByUsername(@Param("username") String name);

}
