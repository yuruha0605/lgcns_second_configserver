package com.example.lgcns_second_configserver;

import org.springframework.cloud.config.server.EnableConfigServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableConfigServer
public class LgcnsSecondConfigserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(LgcnsSecondConfigserverApplication.class, args);
	}

}
