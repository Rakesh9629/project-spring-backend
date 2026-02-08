package com.example.Email.Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Email.Entity.MemberEntity;


public interface MemberRepo extends JpaRepository<MemberEntity, Integer>{

}
