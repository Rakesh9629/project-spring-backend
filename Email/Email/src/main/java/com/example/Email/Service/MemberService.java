package com.example.Email.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Email.Entity.CourseEntity;
import com.example.Email.Entity.MemberEntity;
import com.example.Email.Repo.CourseRepo;
import com.example.Email.Repo.MemberRepo;

@Service
public class MemberService {
    @Autowired 
    private MemberRepo mem;
    
    @Autowired 
    private CourseRepo course;
    
    public MemberEntity memberCourse(MemberEntity member) {
        CourseEntity cou = course.findById(member.getCourse().get(0).getCourse_id()).orElse(null);
        
        if (cou != null) {
            member.setCourse(List.of(cou));
        }
        
        return mem.save(member);
    }
}

