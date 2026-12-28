package com.mahjongbuddy.integration;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.mahjongbuddy.table.dto.TableRequest;
import com.mahjongbuddy.user.dto.LoginRequest;
import com.mahjongbuddy.user.dto.RegisterRequest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = "jwt.secret=dGVzdC1vbmx5LW1haGpvbmdidWRkeS1qd3Qtc2VjcmV0LWtleS0yNTZiaXRz")
@Transactional
class FullFlowSpringBootTest {
	@LocalServerPort
	private int port;

	@Autowired
	RestTemplateBuilder restTemplateBuilder;

	private String base() {
		return "http://localhost:" + port;
	}

//	註冊 -> 登入 -> JWT -> 建桌 -> 列表
	@Test
	void endToEnd_createTable_success() {
		RestTemplate client = restTemplateBuilder.build();
		// 註冊
		RegisterRequest reg = new RegisterRequest("e2eUser", "pass123", "使用者測試");
		ResponseEntity<Void> regResp = client.postForEntity(base() + "/api/users/register", reg, Void.class);
		assertThat(regResp.getStatusCode()).isEqualTo(HttpStatus.OK);
		// 登入拿 token
		LoginRequest login = new LoginRequest("e2eUser", "pass123");
		Map<?, ?> loginResp = client.postForObject(base() + "/api/users/login", login, Map.class);
		String token = (String) loginResp.get("accessToken");
		assertThat(token).isNotBlank();
		// 建牌桌
		HttpHeaders hdr = new HttpHeaders();
		hdr.setBearerAuth(token);
		hdr.setContentType(MediaType.APPLICATION_JSON);
		TableRequest req = new TableRequest("測試", "仁愛路 99 號", LocalDateTime.now().plusDays(1), "50/20 兩圈");
		HttpEntity<TableRequest> entity = new HttpEntity<>(req, hdr);
		ResponseEntity<Map> createResp = client.exchange(base() + "/api/tables", HttpMethod.POST, entity, Map.class);
		assertThat(createResp.getStatusCode()).isEqualTo(HttpStatus.OK);
		Long tableId = Long.valueOf(createResp.getBody().get("id").toString());
		// 查列表驗證
		HttpEntity<Void> authEntity = new HttpEntity<>(hdr);
		ResponseEntity<Map[]> listResp = client.exchange(base() + "/api/tables", HttpMethod.GET, authEntity,
				Map[].class);
		assertThat(listResp.getStatusCode()).isEqualTo(HttpStatus.OK);
		boolean found = false;
		for (Map<?, ?> t : listResp.getBody()) {
			if (tableId.equals(Long.valueOf(t.get("id").toString()))) {
				found = true;
				assertThat(t.get("title")).isEqualTo("測試");
				break;
			}
		}
		assertThat(found).isTrue();
	}
}
