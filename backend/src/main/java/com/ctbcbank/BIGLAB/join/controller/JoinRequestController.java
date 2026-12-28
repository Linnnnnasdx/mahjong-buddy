package com.ctbcbank.BIGLAB.join.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ctbcbank.BIGLAB.join.dto.JoinRequestDecision;
import com.ctbcbank.BIGLAB.join.dto.JoinRequestDto;
import com.ctbcbank.BIGLAB.join.dto.JoinRequestView;
import com.ctbcbank.BIGLAB.join.service.JoinRequestService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/tables/{tableId}/requests")
@RequiredArgsConstructor
@CrossOrigin
public class JoinRequestController {
	private final JoinRequestService service;
	
	// 送出申請加入請求
	@PostMapping
	public ResponseEntity<Long> request(@PathVariable Long tableId,Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		Long reqId = service.request(new JoinRequestDto(tableId, userId));
		return ResponseEntity.ok(reqId);
	}
	
	// 取得待審核列表
	@GetMapping
	public List<JoinRequestView> list(@PathVariable Long tableId, Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		return service.listPending(tableId, userId);
	}
	
	// 房主選擇
	@PatchMapping
	public ResponseEntity<Void> decide(@PathVariable Long tableId,
			@Valid @RequestBody JoinRequestDecision dto,
			Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		service.decide(tableId, dto, userId);
		return ResponseEntity.noContent().build();
	}
}
