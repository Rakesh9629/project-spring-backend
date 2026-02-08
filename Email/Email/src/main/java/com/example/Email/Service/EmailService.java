package com.example.Email.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.example.Email.Entity.EmailEntity;
import com.example.Email.Repo.EmailRepo;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	@Autowired JavaMailSender sender;
	
	@Autowired EmailRepo repo;
	public String sendemathod(String receiver,String subject,String body) {
		try {
		MimeMessage message=sender.createMimeMessage();
		MimeMessageHelper helper=new MimeMessageHelper(message,false);
		
			helper.setTo(receiver);
	
		helper.setSubject(subject);
		helper.setText(body);
		sender.send(message);
		
		EmailEntity email=new EmailEntity();
		email.setReceiver(receiver);
		email.setSubject(subject);
		email.setBody(body);
		repo.save(email);
		return "Mail Sender sucessfully"+receiver;
		
	}	 catch (MessagingException e) {
		return "Mail Not Found"+receiver;
	}}
	
}
