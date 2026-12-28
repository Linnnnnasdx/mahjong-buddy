package com.ctbcbank.BIGLAB.notification;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "notification")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Long userId;
	
	@Enumerated(EnumType.STRING)
	private NotificationType type;
	
	private Long referenceId;
	
	private Long referenceTableId;
	
	@Column(length = 255)
	private String message;
	
	@Builder.Default
	private boolean isRead = false;
	@Builder.Default
	private Instant createdAt = Instant.now();
	
	public enum NotificationType{
		REQUEST_SUBMITTED,
		REQUEST_APPROVED,
		REQUEST_REJECTED,
		MEMBER_LEFT,
		TABLE_DELETE
	}
}
