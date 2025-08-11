package com.employeesystem.emsbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class EmailService {
	@Autowired
	private JavaMailSender JMS;
	
	
	public void sendLoginMail(String email) {
		SimpleMailMessage msg=new SimpleMailMessage();
		msg.setFrom("sanganivenkatesh432@gmail.com");
		msg.setTo(email);
		msg.setSubject("Account created Successful at Alacriri");
		msg.setText("You have successfully created account in Alacriti portal");
		try {
			JMS.send(msg);
		}catch(MailException e) {
			System.out.println(e);
		}
		
	}
	

}
