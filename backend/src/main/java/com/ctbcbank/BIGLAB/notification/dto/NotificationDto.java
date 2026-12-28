package com.ctbcbank.BIGLAB.notification.dto;

import java.time.Instant;

import com.ctbcbank.BIGLAB.notification.Notification;
import com.ctbcbank.BIGLAB.notification.Notification.NotificationType;

public record NotificationDto(
		Long id,
		NotificationType type,
		Long referenceId,
		Long referenceTableId,
		String message,
		Boolean isRead,
		Instant createdAt
		) {
	public static NotificationDto of(Notification n) {
		return new NotificationDto(
				n.getId(),
				n.getType(),
				n.getReferenceId(),
				n.getReferenceTableId(),
				n.getMessage(),
				n.isRead(),
				n.getCreatedAt());
	}
}
