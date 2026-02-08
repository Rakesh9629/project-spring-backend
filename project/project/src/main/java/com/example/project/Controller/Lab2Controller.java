package com.example.project.Controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.Entity.Lab2Entity;
import com.example.project.Service.Lab2Service;

@RestController
public class Lab2Controller {

	@Autowired Lab2Service std;
	 @GetMapping("/search")
	 public Lab2Entity get() {
		 return std.getdata();
	 }
	  
}
