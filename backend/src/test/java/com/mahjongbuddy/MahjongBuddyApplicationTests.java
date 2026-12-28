package com.mahjongbuddy;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = "jwt.secret=dGVzdC1vbmx5LW1haGpvbmdidWRkeS1qd3Qtc2VjcmV0LWtleS0yNTZiaXRz")
class MahjongBuddyApplicationTests {

	@Test
	void contextLoads() {
	}

}
