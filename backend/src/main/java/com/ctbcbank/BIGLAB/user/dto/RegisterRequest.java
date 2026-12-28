package com.ctbcbank.BIGLAB.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RegisterRequest(
	@NotBlank
	@Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,20}$",
	message = "使用者帳號必須為6位以上，20位以下的英數字組合。")
	String username,
	
	@NotBlank
	@Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,20}$",
	message = "密碼必須為6位以上，20位以下的英數字組合。")
	String password,
	
	@NotBlank
	String nickname) {}
