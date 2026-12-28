package com.ctbcbank.BIGLAB.table.dto;

import java.time.LocalDateTime;

public record TableDetailDto(
		Long id,
		String title,
		String address,
		LocalDateTime startTime,
		int currentMembers,
		String ruleNote,
		String ownerNickName,
		String status,
		String role
	) {}
