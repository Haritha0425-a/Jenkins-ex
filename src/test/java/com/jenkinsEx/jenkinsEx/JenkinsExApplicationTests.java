package com.jenkinsEx.jenkinsEx;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.logging.Logger;

@RunWith(SpringRunner.class)
@SpringBootTest
class JenkinsExApplicationTests {

	Logger logger= Logger.getLogger(JenkinsExApplicationTests.class.getName());

	@Test
	void contextLoads() {

		logger.info("in context loads test");
	}

}
