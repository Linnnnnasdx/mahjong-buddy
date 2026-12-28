package com.ctbcbank.BIGLAB.join.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ctbcbank.BIGLAB.join.JoinRequest;

public interface JoinRequestRepository extends JpaRepository<JoinRequest, Long> {
	List<JoinRequest> findByTableIdAndStatus(Long tableId, JoinRequest.Status status);

	List<JoinRequest> findByUserId(Long userId);

	boolean existsByTableIdAndUserIdAndStatus(
			Long tableId, Long userId, JoinRequest.Status status);
	void deleteByTableId(Long tableId);
}