package com.ctbcbank.BIGLAB.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>{
	boolean existsByUsername(String username);
	boolean existsByNickname(String nickname);
	Optional<User> findByUsername(String username);
	Optional<User> findById(Long userId);
}
