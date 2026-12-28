package com.mahjongbuddy.user;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.mahjongbuddy.security.JwtResponse;
import com.mahjongbuddy.security.JwtTokenProvider;
import com.mahjongbuddy.user.dto.LoginRequest;
import com.mahjongbuddy.user.dto.RegisterRequest;

@ExtendWith(MockitoExtension.class)
class AuthServiceUnitTest {
   @Mock
   private UserRepository userRepo;
   @Mock
   private PasswordEncoder passwordEncoder;
   @Mock
   private JwtTokenProvider jwtProvider;
   @InjectMocks
   private AuthService authService;
   private final RegisterRequest registerReq =
       new RegisterRequest("alice", "rawPass", "Alice");
   private final LoginRequest loginReq =
       new LoginRequest("bob", "secret");
   @BeforeEach
   void setUp() {

   }
   @Test
   void register_success() {
       // 帳號不存在
       when(userRepo.existsByUsername("alice")).thenReturn(false);
       // 密碼雜湊
       when(passwordEncoder.encode("rawPass")).thenReturn("hashed");
       when(userRepo.save(any(User.class))).thenAnswer(inv ->{
    	   User u = inv.getArgument(0);
    	   u.setId(42L);
    	   return u;
       });
       when(jwtProvider.createToken(anyLong(), anyString()))
       .thenReturn("token-xyz");
       JwtResponse resp = authService.register(registerReq);
       assertThat(resp.accessToken()).isEqualTo("token-xyz");
       assertThat(resp.tokenType()).isEqualTo("Bearer");
       assertThat(resp.userId()).isEqualTo(42L);
       assertThat(resp.nickname()).isEqualTo("Alice");
   }
   @Test
   void register_duplicateUsername_throws() {
       when(userRepo.existsByUsername("alice")).thenReturn(true);
       assertThatThrownBy(() -> authService.register(registerReq))
           .isInstanceOf(IllegalStateException.class)
           .hasMessageContaining("username is existing!");
       verify(userRepo).existsByUsername("alice");
       verify(userRepo, never()).save(any());
   }
   @Test
   void login_success() {
       // user 存在
       User u = new User();
       u.setId(7L);
       u.setUsername("bob");
       u.setPasswordHash("hashSecret");
       u.setNickname("Bobby");
       when(userRepo.findByUsername("bob")).thenReturn(Optional.of(u));
       when(passwordEncoder.matches("secret", "hashSecret")).thenReturn(true);
       when(jwtProvider.createToken(7L, "Bobby")).thenReturn("jwt-123");
       // Act
       JwtResponse resp = authService.login(loginReq);
       // Assert
       assertThat(resp.accessToken()).isEqualTo("jwt-123");
       assertThat(resp.tokenType()).isEqualTo("Bearer");
       assertThat(resp.userId()).isEqualTo(7L);
       assertThat(resp.nickname()).isEqualTo("Bobby");
       verify(userRepo).findByUsername("bob");
       verify(passwordEncoder).matches("secret", "hashSecret");
       verify(jwtProvider).createToken(7L, "Bobby");
   }
   @Test
   void login_wrongPassword_throws() {
       User u = new User();
       u.setId(8L);
       u.setUsername("bob");
       u.setPasswordHash("hashSecret");
       when(userRepo.findByUsername("bob")).thenReturn(Optional.of(u));
       when(passwordEncoder.matches("wrong", "hashSecret")).thenReturn(false);
       assertThatThrownBy(() -> authService.login(new LoginRequest("bob", "wrong")))
           .isInstanceOf(IllegalArgumentException.class)
           .hasMessageContaining("密碼錯誤");
       verify(userRepo).findByUsername("bob");
       verify(passwordEncoder).matches("wrong", "hashSecret");
       verify(jwtProvider, never()).createToken(anyLong(), anyString());
   }
   @Test
   void login_nonexistentUser_throws() {
       when(userRepo.findByUsername("nobody")).thenReturn(Optional.empty());
       assertThatThrownBy(() -> authService.login(new LoginRequest("nobody", "pw")))
           .isInstanceOf(NoSuchElementException.class)
           .hasMessageContaining("使用者不存在");
       verify(userRepo).findByUsername("nobody");
       verify(passwordEncoder, never()).matches(any(), any());
       verify(jwtProvider, never()).createToken(anyLong(), anyString());
   }
}
