package com.ctbcbank.BIGLAB.join.dto;

// 房主審核
public record JoinRequestDecision(
		Long requestId,
		boolean approve		// true=APPROVE, false=REJECT
		) {}
