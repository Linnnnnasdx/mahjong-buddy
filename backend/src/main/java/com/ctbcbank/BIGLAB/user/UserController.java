package com.ctbcbank.BIGLAB.user;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ctbcbank.BIGLAB.security.JwtResponse;
import com.ctbcbank.BIGLAB.user.dto.ChangePasswordDto;
import com.ctbcbank.BIGLAB.user.dto.LoginRequest;
import com.ctbcbank.BIGLAB.user.dto.LoginResponse;
import com.ctbcbank.BIGLAB.user.dto.RegisterRequest;
import com.ctbcbank.BIGLAB.user.dto.UserProfileDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin
public class UserController {
	private final AuthService service;

	@PostMapping("/register")
	public ResponseEntity<JwtResponse> register(@Valid @RequestBody RegisterRequest r) {
		JwtResponse resp = service.register(r);
		return ResponseEntity.ok(resp);
	}

	@PostMapping("/login")
	public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest r) {
		JwtResponse resp = service.login(r);
		return ResponseEntity.ok(resp);
	}

	// 從前端清掉token就好
	@PostMapping("/logout")
	public ResponseEntity<Void> logout() {
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/me")
	public UserProfileDto me(Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		return service.getProfile(userId);
	}

	@PatchMapping("/me")
	public UserProfileDto updateMe(Authentication auth, 
			@Valid @RequestBody UserProfileDto dto) {
		Long userId = Long.valueOf(auth.getName());
		return service.updateProfile(userId, dto);
	}
	
	@PatchMapping("/me/password")
	public void changePassword(Authentication auth,
			@Valid @RequestBody ChangePasswordDto dto) {
		Long userId = Long.valueOf(auth.getName());
		service.changePassword(userId, dto);
	}

}