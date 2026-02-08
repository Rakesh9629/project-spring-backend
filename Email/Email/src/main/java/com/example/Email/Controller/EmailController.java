package com.example.Email.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Email.Service.EmailService;

@RestController
public class EmailController {
	@Autowired EmailService ser;
	
	@PostMapping("/email")
	public String getdata(@RequestParam String receiver,@RequestParam String Subject,@RequestParam String body) {
		return ser.sendemathod(receiver, Subject, body);
	}
        
}
