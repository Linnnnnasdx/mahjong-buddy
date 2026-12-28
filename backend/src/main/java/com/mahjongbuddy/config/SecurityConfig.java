package com.mahjongbuddy.config;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
	@Value("${jwt.secret:}")
	private String jwtSecret;

	@Bean
	public SecretKey jwtSigningKey() {
		if (jwtSecret != null && !jwtSecret.isBlank()) {
			byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
			return Keys.hmacShaKeyFor(keyBytes);
		}
		return Keys.secretKeyFor(SignatureAlgorithm.HS256);
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http, JwtDecoder jwtDecoder) throws Exception {
		http
				// 關掉 CSRF、Session
				.csrf(csrf -> csrf.disable())
				.sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth
						// 放行註冊／登入
						.requestMatchers("/api/users/register", "/api/users/login", "/api/users/logout").permitAll()
						// 放行 H2 Console
						.requestMatchers("/h2-console/**").permitAll()
						// 其他 API 都需要驗證
						.requestMatchers("/api/**").authenticated()
						// 放行前端靜態資源與 Angular SPA 路由
						.anyRequest().permitAll())
				.oauth2ResourceServer(oauth2 -> oauth2
						.jwt(jwt -> jwt.decoder(jwtDecoder)))
				.headers(headers -> headers.frameOptions(frame -> frame.disable()));
		return http.build();
	}

	@Bean
	public JwtDecoder jwtDecoder(SecretKey jwtSigningKey) {
		return NimbusJwtDecoder
				.withSecretKey(jwtSigningKey)
				.build();
	}
}