package com.ctbcbank.BIGLAB.user;

import java.util.NoSuchElementException;
import java.util.Objects;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ctbcbank.BIGLAB.security.JwtResponse;
import com.ctbcbank.BIGLAB.security.JwtTokenProvider;
import com.ctbcbank.BIGLAB.user.dto.ChangePasswordDto;
import com.ctbcbank.BIGLAB.user.dto.LoginRequest;
import com.ctbcbank.BIGLAB.user.dto.RegisterRequest;
import com.ctbcbank.BIGLAB.user.dto.UserProfileDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	private final UserRepository userRepo;
	private final PasswordEncoder passwordEncoder;
	private final JwtTokenProvider jwtProvider;

	@Transactional
	public JwtResponse register(RegisterRequest req) {
		if (userRepo.existsByUsername(req.username())) {
			throw new IllegalStateException("username is existing!");
		}
		if (userRepo.existsByNickname(req.nickname())) {
			throw new IllegalStateException("nickname is existing");
		}
		User u = new User();
		u.setUsername(req.username());
		// 密碼雜湊
		u.setPasswordHash(passwordEncoder.encode(req.password()));
		u.setNickname(req.nickname());
		userRepo.save(u);
		// 簽發JWT
		String token = jwtProvider.createToken(u.getId(), u.getNickname());
		return new JwtResponse(token, "Bearer", u.getId(), u.getNickname());
	}

	@Transactional
	public JwtResponse login(LoginRequest req) {
		User u = userRepo.findByUsername(req.username()).orElseThrow(() -> new NoSuchElementException("使用者不存在"));
		if (!passwordEncoder.matches(req.password(), u.getPasswordHash())) {
			throw new IllegalArgumentException("密碼錯誤");
		}
		String token = jwtProvider.createToken(u.getId(), u.getNickname());
		return new JwtResponse(token, "Bearer", u.getId(), u.getNickname());
	}

	// 個人頁面
	@Transactional
	public UserProfileDto getProfile(Long userId) {
		User u = userRepo.findById(userId).orElseThrow(() -> new NoSuchElementException("使用者不存在"));
		return UserProfileDto.of(u);
	}

	// 個人頁面更新
	@Transactional
	public UserProfileDto updateProfile(Long userId, UserProfileDto dto) {
		if (userRepo.existsByNickname(dto.nickname())
				&& !userRepo.findById(userId).orElseThrow().getNickname().equals(dto.nickname())) {
			throw new IllegalStateException("暱稱已被使用");
		}
		User u = userRepo.findById(userId).orElseThrow(() -> new NoSuchElementException("使用者不存在"));
		u.setNickname(dto.nickname());
		u.setContact(dto.contact());
		u.setIntroduce(dto.introduce());
		return UserProfileDto.of(u);
	}

	// 改密碼
	@Transactional
	public void changePassword(Long userId, ChangePasswordDto dto) {
		User u = userRepo.findById(userId).orElseThrow(() -> new NoSuchElementException("使用者不存在"));
		if (!Objects.equals(u.getContact(), dto.contact()))
			throw new AccessDeniedException("聯絡方式輸入錯誤");
		u.setPasswordHash(passwordEncoder.encode(dto.newPassword()));
	}

}
