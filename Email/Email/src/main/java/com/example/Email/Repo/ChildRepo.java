package com.example.Email.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Email.Entity.ChildEntity;

@Repository
public interface ChildRepo extends JpaRepository<ChildEntity, Integer> {
	
	}
