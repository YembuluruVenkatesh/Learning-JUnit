package com.example.JUnit;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@AutoConfigureMockMvc
@org.springframework.test.context.ActiveProfiles("test")
class JUnitLearningApplicationTests {

	@Test
	void contextLoads() {
		System.out.println("JUnit is working!");
	}

}
