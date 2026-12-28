package com.ctbcbank.BIGLAB.user.dto;

import com.ctbcbank.BIGLAB.user.User;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserProfileDto(
		@NotBlank String nickname,
		@Size(max = 50) String contact,
		@Size(max = 300) String introduce) {
	public static UserProfileDto of(User u) {
		return new UserProfileDto(u.getNickname(), u.getContact(), u.getIntroduce());
	}
}