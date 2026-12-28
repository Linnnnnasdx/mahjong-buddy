package com.ctbcbank.BIGLAB.notification.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ctbcbank.BIGLAB.notification.Notification;
import com.ctbcbank.BIGLAB.notification.dto.NotificationDto;
import com.ctbcbank.BIGLAB.notification.service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/notifications")
@RequiredArgsConstructor
@CrossOrigin
public class NotificationController {
	private final NotificationService service;
	
	// 通知列表
	@GetMapping
	public List<NotificationDto> list(Authentication auth){
		Long userId = Long.valueOf(auth.getName());
		return service.listAll(userId);
	}
	
	// 已讀
	@PatchMapping("/{id}/read")
	public void markRead(Authentication auth,@PathVariable Long id) {
		Long userId = Long.valueOf(auth.getName());
		service.markRead(userId, id);
	}
}
