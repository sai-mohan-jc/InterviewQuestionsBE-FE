package com.banking.notification.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notification")
public class NotificationFiegn {
	
	@GetMapping("/send-message")
	String sendMessage() {
		return "Testing Fiegn";
	}
	

}
