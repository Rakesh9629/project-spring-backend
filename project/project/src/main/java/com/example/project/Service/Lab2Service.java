package com.example.project.Service;

import org.springframework.stereotype.Service;

import com.example.project.Entity.Lab2Entity;

@Service
public class Lab2Service {
         
	public Lab2Entity getdata() {
		Lab2Entity std= new Lab2Entity();
		std.setId(1);
		std.setName("Anand");
		std.setDes("Trainer");
		return std;
	}
}
