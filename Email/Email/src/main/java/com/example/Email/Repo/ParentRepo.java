package com.example.Email.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Email.Entity.ParentEntity;

@Repository
public interface ParentRepo extends JpaRepository<ParentEntity, Integer> {

}
