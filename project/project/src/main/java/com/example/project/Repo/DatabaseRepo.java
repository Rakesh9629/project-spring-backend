package com.example.project.Repo;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.project.Entity.DatabaseEntity;

import jakarta.transaction.Transactional;

@Repository

public interface DatabaseRepo extends JpaRepository<DatabaseEntity, Integer>,PagingAndSortingRepository<DatabaseEntity, Integer> {

	List<DatabaseEntity> findByNameAndAmount(String name, long amount);
      	List<DatabaseEntity> findByNameIn(List<String>name);

	List<DatabaseEntity> findByNameStartingWith(String name);
	@Query("SELECT d FROM DatabaseEntity d")
	List<DatabaseEntity> rakesh();
	
	@Query("SELECT d From DatabaseEntity d WHERE d.id=:id")
	List<DatabaseEntity> narain(@Param("id")int id);
    
	@Transactional
	@Modifying
	@Query("DELETE From DatabaseEntity d WHERE d.id=:id")
	void  nish(@Param("id")int id);
}

