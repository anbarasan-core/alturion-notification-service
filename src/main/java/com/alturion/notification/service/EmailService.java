package com.alturion.notification.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	private final JavaMailSender javaMailSender;
	private final String senderEmail;
	private final String welcomeSubject;
	private final String welcomeBody;

	public EmailService(JavaMailSender javaMailSender, @Value("${spring.mail.username}") String senderEmail,
			@Value("${app.mail.welcome.subject}") String welcomeSubject,
			@Value("${app.mail.welcome.body}") String welcomeBody) {
		this.javaMailSender = javaMailSender;
		this.senderEmail = senderEmail;
		this.welcomeSubject = welcomeSubject;
		this.welcomeBody = welcomeBody;
	}

	public void sendWelcomeEmail(String recipientEmail, String firstName) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(recipientEmail);
		message.setFrom(senderEmail);
		message.setSubject(welcomeSubject);
		message.setText(welcomeBody.replace("{firstName}", firstName));

		javaMailSender.send(message);
	}
}
