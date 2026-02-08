package com.example.Email.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Email.Entity.ParentEntity;
import com.example.Email.Service.ParentService;

@RestController
public class ParentController {
	@Autowired ParentService service;
	@PostMapping("/save")
	public ParentEntity savedata(@RequestBody ParentEntity entity) {
		return service.savedata(entity);
	}

}
