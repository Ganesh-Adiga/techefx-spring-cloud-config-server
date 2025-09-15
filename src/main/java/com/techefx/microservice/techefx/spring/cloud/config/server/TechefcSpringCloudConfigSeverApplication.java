package com.techefx.microservice.techefx.spring.cloud.config.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class TechefcSpringCloudConfigSeverApplication {

	public static void main(String[] args) {
		SpringApplication.run(TechefcSpringCloudConfigSeverApplication.class, args);
	}

}
