package com.ctbcbank.BIGLAB.table.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.autoconfigure.security.reactive.PathRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ctbcbank.BIGLAB.table.dto.TableDetailDto;
import com.ctbcbank.BIGLAB.table.dto.TableListDto;
import com.ctbcbank.BIGLAB.table.dto.TableRequest;
import com.ctbcbank.BIGLAB.table.service.TableService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/tables")
@RequiredArgsConstructor
public class TableController {
	private final TableService service;

	// 建桌
	@PostMapping
	public TableListDto create(@Valid @RequestBody TableRequest r, Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		return service.create(r, userId);
	}

	// 列表
	@GetMapping
	public List<TableListDto> listOpen() {
		return service.listOpen();
	}

	// 細節
	@GetMapping("/{id}")
	public TableDetailDto detail(@PathVariable Long id, Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		return service.detail(id, userId);
	}

	// 修改
	@PatchMapping("/{id}")
	public TableListDto update(@PathVariable Long id, @Valid @RequestBody TableRequest r, Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		return service.update(id, r, userId);
	}

	// 刪除
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id, Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		service.delete(id, userId);
	}

	// 查詢
	@GetMapping("/search")
	public List<TableListDto> search(@RequestParam(name = "kw", required = false) String kw,
			@RequestParam(name = "date", required = false) @DateTimeFormat(iso = ISO.DATE) LocalDate date) {
		return service.search(kw, date);
	}

	// 使用者建立的牌桌列表
	@GetMapping("/mine")
	public List<TableListDto> listMine(Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		return service.listByOwner(userId);
	}

	// 使用者已加入的牌桌列表
	@GetMapping("/joined")
	public List<TableListDto> listJoined(Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		return service.listJoined(userId);
	}

	// 參加者退出房間
	@PostMapping("/{id}/quit")
	public void quit(@PathVariable Long id, Authentication auth) {
		Long userId = Long.valueOf(auth.getName());
		service.quit(id, userId);
	}
}
