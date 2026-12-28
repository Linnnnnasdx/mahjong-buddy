package com.ctbcbank.BIGLAB.notification.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ctbcbank.BIGLAB.notification.Notification;
import com.ctbcbank.BIGLAB.notification.Notification.NotificationType;
import com.ctbcbank.BIGLAB.notification.dto.NotificationDto;
import com.ctbcbank.BIGLAB.notification.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {
	private final NotificationRepository repo;
	
	@Transactional
	public Notification create(Long userId,NotificationType type,Long refId,Long refTableId,String message) {
		Notification n = Notification.builder()
				.userId(userId)
				.type(type)
				.referenceId(refId)
				.referenceTableId(refTableId)
				.message(message)
				.build();
		return repo.save(n);
	}
	
	@Transactional
	// 依照userId取得通知(最新的在前)
	public List<NotificationDto> listAll(Long userId){
		return repo.findByUserIdOrderByCreatedAtDesc(userId)
				.stream()
				.map(NotificationDto::of)
				.collect(Collectors.toList());
	}
	
	@Transactional
	// 已讀
	public void markRead(Long userId, Long notifId) {
		Notification n = repo.findById(notifId)
				.filter(x -> x.getUserId().equals(userId))
				.orElseThrow(() -> new IllegalStateException("通知不存在!"));
		n.setRead(true);
		repo.save(n);
	}
	
}
