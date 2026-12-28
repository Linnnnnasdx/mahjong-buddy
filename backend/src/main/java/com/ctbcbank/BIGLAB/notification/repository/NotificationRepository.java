package com.ctbcbank.BIGLAB.notification.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ctbcbank.BIGLAB.notification.Notification;
import com.ctbcbank.BIGLAB.notification.Notification.NotificationType;

public interface NotificationRepository extends JpaRepository<Notification,Long>{
	List<Notification> findByUserIdOrderByCreatedAtDesc(Long userId);
	void deleteByReferenceTableId(Long referenceTableId);
}
