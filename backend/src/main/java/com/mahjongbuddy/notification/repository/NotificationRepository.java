package com.mahjongbuddy.notification.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mahjongbuddy.notification.Notification;
import com.mahjongbuddy.notification.Notification.NotificationType;

public interface NotificationRepository extends JpaRepository<Notification,Long>{
	List<Notification> findByUserIdOrderByCreatedAtDesc(Long userId);
	void deleteByReferenceTableId(Long referenceTableId);
}
