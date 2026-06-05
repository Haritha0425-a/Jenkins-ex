package com.jenkinsEx.jenkinsEx;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.logging.Logger;

@SpringBootApplication
public class JenkinsExApplication {

	Logger logger= Logger.getLogger(JenkinsExApplication.class.getName());

	@PostConstruct
	public void init() {
		logger.info("Application is initializing...");
	}

	public static void main(String[] args) {
		SpringApplication.run(JenkinsExApplication.class, args);
	}

}
