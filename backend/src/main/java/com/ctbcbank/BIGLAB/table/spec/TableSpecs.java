package com.ctbcbank.BIGLAB.table.spec;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.data.jpa.domain.Specification;

import com.ctbcbank.BIGLAB.table.Table;

public class TableSpecs {
	   // 標題 or 地址 (不分大小寫)
	   public static Specification<Table> keywordLike(String kw) {
	       return (root, query, cb) -> {
	           if (kw == null || kw.isBlank()) return null;
	           String pattern = "%" + kw.toLowerCase() + "%";
	           return cb.or(
	               cb.like(cb.lower(root.get("title")), pattern),
	               cb.like(cb.lower(root.get("address")), pattern)
	           );
	       };
	   }
	   // startTime 
	   public static Specification<Table> dateEquals(LocalDate date) {
	       return (root, query, cb) -> {
	           if (date == null) return null;
	           LocalDateTime start = date.atStartOfDay();
	           LocalDateTime end   = date.atTime(LocalTime.MAX);
	           return cb.between(root.get("startTime"), start, end);
	       };
	   }
	}
