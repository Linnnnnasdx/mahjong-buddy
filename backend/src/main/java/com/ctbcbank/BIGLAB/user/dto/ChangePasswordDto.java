package com.ctbcbank.BIGLAB.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ChangePasswordDto(
		@NotBlank @Size(max=50) String contact,
		@NotBlank
		@Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,20}$",
		message = "新密碼需為6位以上，20位以下的英數字組合。")
		String newPassword
		) {

}
