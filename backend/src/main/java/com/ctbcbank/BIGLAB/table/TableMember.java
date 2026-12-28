package com.ctbcbank.BIGLAB.table;

import com.ctbcbank.BIGLAB.user.User;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@jakarta.persistence.Table(name = "table_members",
	uniqueConstraints = @UniqueConstraint(columnNames = { "table_id","user_id" }))
@Data
public class TableMember {
	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	   private Long id;
	 
	   @ManyToOne(optional = false)
	   @JoinColumn(name = "table_id")
	   private Table table;
	   
	   @ManyToOne(optional = false)
	   @JoinColumn(name = "user_id")
	   private User user;
	   
	   public enum Role { OWNER, MEMBER,GUEST }
	   
	   @Enumerated(EnumType.STRING)
	   private Role role = Role.GUEST;
	   
}
