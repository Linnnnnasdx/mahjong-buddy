package com.ctbcbank.BIGLAB.table.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.ctbcbank.BIGLAB.table.TableMember;

public interface TableMemberRepository extends JpaRepository<TableMember, Long> {
	int countByTableId(Long tableId);

	List<TableMember> findByUserId(Long userId);

	void deleteByTableId(Long tableId);

	boolean existsByTableIdAndUserId(Long tableId, Long userId);

	long deleteByTableIdAndUserId(Long tableId, Long userId);

	List<Long> findUserIdByTableId(@Param("tableId") Long tableId);
	
	List<TableMember> findByTableId(Long tableId);
}
