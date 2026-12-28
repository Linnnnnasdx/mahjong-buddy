package com.ctbcbank.BIGLAB.join;

import java.time.Instant;

import com.ctbcbank.BIGLAB.table.Table;
import com.ctbcbank.BIGLAB.user.User;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
// uniqueConstraints 防止同一人對同一桌重複送申請
@jakarta.persistence.Table(name = "join_requests", uniqueConstraints = @UniqueConstraint(columnNames = { "table_id",
		"user_id" }))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JoinRequest {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	// 申請加入的牌局
	@ManyToOne(optional = false)
	@JoinColumn(name = "table_id")
	private Table table;
	// 申請者
	@ManyToOne(optional = false)
	@JoinColumn(name = "user_id")
	private User user;
	// 申請狀態(預設是PENDING)
	@Enumerated(EnumType.STRING)
	@Builder.Default
	private Status status = Status.PENDING;
	
	// 申請時間
	@Builder.Default
	private Instant requestedAt = Instant.now();
	
	// 審核時間（接受或拒絕時填入）
	private Instant decidedAt;
	
	// 審核者（房主）ID
	private Long decidedBy;

	public enum Status {
		PENDING, // 待審核
		APPROVED, // 接受
		REJECTED // 拒絕
	}
}
