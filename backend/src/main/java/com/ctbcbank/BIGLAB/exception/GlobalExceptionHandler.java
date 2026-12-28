package com.ctbcbank.BIGLAB.exception;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	// 處理@Vaild驗證失敗
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<String> validationError(MethodArgumentNotValidException ex) {
		return ResponseEntity.badRequest().body(ex.getMessage());
	}

	// 參數or商業邏輯錯誤
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<String> badRequest(IllegalArgumentException ex) {
		return ResponseEntity.badRequest().body(ex.getMessage());
	}

	// 不合法
	@ExceptionHandler(IllegalStateException.class)
	public ResponseEntity<String> conflict(IllegalStateException ex) {
		return ResponseEntity.status(409).body(ex.getMessage());
	}

	// 找不到資料
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<String> handleNotFound(NoSuchElementException ex) {
		return ResponseEntity.status(404).body(ex.getMessage());
	}
	
	// 訪問被拒
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<String> handle403(AccessDeniedException ex) {
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ex.getMessage());
	}
}