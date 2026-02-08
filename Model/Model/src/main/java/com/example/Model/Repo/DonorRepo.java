package com.example.Model.Repo;

import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository;

import com.example.Model.Entity.DonorEntity;

@Repository 
public interface DonorRepo extends JpaRepository<DonorEntity, Integer>{}