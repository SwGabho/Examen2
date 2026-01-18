package com.expa2.eurekaEGAT;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaEgatApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaEgatApplication.class, args);
	}

}
