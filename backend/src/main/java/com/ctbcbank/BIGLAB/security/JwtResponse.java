package com.ctbcbank.BIGLAB.security;

public record JwtResponse(
		String accessToken,
		String tokenType,
		Long userId,
		String nickname) {

}
