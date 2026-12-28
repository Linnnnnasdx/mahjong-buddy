package com.mahjongbuddy.table.dto;

import java.time.LocalDateTime;

public record TableListDto(
		Long id,
		String title,
		String address,
		LocalDateTime startTime,
		int currentMembers,
		String status) {}
