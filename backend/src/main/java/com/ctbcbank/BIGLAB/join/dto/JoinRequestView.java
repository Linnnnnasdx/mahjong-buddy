package com.ctbcbank.BIGLAB.join.dto;

import java.time.Instant;

// 房主查看申請
public record JoinRequestView(
		Long id,
		Long userId,
		String userNickname,
		Instant requestedAt
) {}
