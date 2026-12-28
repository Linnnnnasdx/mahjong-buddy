package com.ctbcbank.BIGLAB.table.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TableRequest( 
	@NotBlank String title,
	@NotBlank String address,
	@NotNull LocalDateTime startTime,
	@NotBlank String ruleNote
	) {}
