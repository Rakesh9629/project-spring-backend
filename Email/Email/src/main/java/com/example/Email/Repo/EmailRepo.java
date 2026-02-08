package com.example.Email.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Email.Entity.EmailEntity;

@Repository
public interface EmailRepo extends JpaRepository <EmailEntity,Integer> {

}
