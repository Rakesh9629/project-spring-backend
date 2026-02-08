package com.example.Email.Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Email.Entity.CourseEntity;




public interface CourseRepo extends JpaRepository<CourseEntity, Integer>{

}