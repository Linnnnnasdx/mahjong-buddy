package com.ctbcbank.BIGLAB.table;

import java.time.LocalDateTime;

import com.ctbcbank.BIGLAB.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@jakarta.persistence.Table(name = "tables")
@Data
public class Table {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "owner_id")
	private User owner;
	
	@Column(nullable = false, length = 60)
	private String title;
	
	@Column(nullable = false)
	private String address;
	
	private LocalDateTime startTime;
	
	private String ruleNote;
	
	private Integer maxSlots = 4;
	
	public enum Status{OPEN,FULL,CLOSED}
	
	@Enumerated(EnumType.STRING)
	private Status status = Status.OPEN;
	
}
	