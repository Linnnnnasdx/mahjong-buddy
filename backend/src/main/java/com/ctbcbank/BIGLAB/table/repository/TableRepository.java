package com.ctbcbank.BIGLAB.table.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.ctbcbank.BIGLAB.table.Table;
import com.ctbcbank.BIGLAB.table.Table.Status;
import com.ctbcbank.BIGLAB.user.User;

public interface TableRepository extends JpaRepository<Table,Long>,JpaSpecificationExecutor<Table>{
	List<Table> findByStatus(Table.Status status);
	List<Table> findByOwner(User owner);
	
}
