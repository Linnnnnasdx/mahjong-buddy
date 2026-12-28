package com.ctbcbank.BIGLAB.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
//	private final JwtTokenProvider jwtTokenProvider;
	@Value("${jwt.secret}")
	private String jwtSecret;
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		System.out.println("fffffffffffffffffffffffffffffffffffffffffffffffffff");
		http
				// 關掉 CSRF、Session
				.csrf(csrf -> csrf.disable())
				.sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth
						// 放行註冊／登入
						.requestMatchers("/api/users/register", "/api/users/login","/api/users/logout").permitAll()
						// 放行 H2 Console
						.requestMatchers("/h2-console/**").permitAll()
						// 其他都要驗證
						.anyRequest().authenticated())
				.oauth2ResourceServer(oauth2 -> oauth2
						.jwt(jwt -> jwt.decoder(jwtDecoder())))
				.headers(headers -> headers.frameOptions(frame -> frame.disable()));
		return http.build();
	}
	
	@Bean
	public JwtDecoder jwtDecoder() {
		byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
		return NimbusJwtDecoder
				.withSecretKey(Keys.hmacShaKeyFor(keyBytes))
				.build();
	}
}