package com.ctbcbank.BIGLAB.user;

import java.time.Instant;

import org.hibernate.annotations.processing.Pattern;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true)
	private String username;
	
	@Column(nullable = false)
	private String passwordHash;
	
	@Column(nullable = false,unique = true )
	private String nickname;
	
	private Instant createdAt = Instant.now();
	
	@Column(length = 10)
	private String contact;
	
	@Column(length = 300)
	private String introduce;
}
