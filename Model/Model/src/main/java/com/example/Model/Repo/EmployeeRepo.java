package com.example.Model.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository;

import com.example.Model.Entity.EmployeeEntity;


@Repository 
 
public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Integer>{ 
 
  
}


