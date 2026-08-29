package com.alturion.notification.kafka;

import com.alturion.notification.event.UserRegisteredEvent;
import com.alturion.notification.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class UserRegisteredEventListener {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserRegisteredEventListener.class);
	private final EmailService emailService;

	public UserRegisteredEventListener(EmailService emailService) {
		this.emailService = emailService;
	}

	@KafkaListener(topics = "user-registered", groupId = "${spring.kafka.consumer.group-id}")
	public void handleUserRegisteredEvent(UserRegisteredEvent event) {
		LOGGER.info("Received user registered event: userId={}, username={}, firstName={}, lastName={}, emailId={}",
				event.getUserId(), event.getUsername(), event.getFirstName(), event.getLastName(), event.getEmailId());
		emailService.sendWelcomeEmail(event.getEmailId(), event.getFirstName());
	}
}
