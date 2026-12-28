package com.mahjongbuddy.table.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.mahjongbuddy.table.Table;
import com.mahjongbuddy.table.Table.Status;
import com.mahjongbuddy.user.User;

public interface TableRepository extends JpaRepository<Table,Long>,JpaSpecificationExecutor<Table>{
	List<Table> findByStatus(Table.Status status);
	List<Table> findByOwner(User owner);
	
}
