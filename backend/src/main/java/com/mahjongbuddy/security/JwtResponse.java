package com.mahjongbuddy.security;

public record JwtResponse(
		String accessToken,
		String tokenType,
		Long userId,
		String nickname) {

}
