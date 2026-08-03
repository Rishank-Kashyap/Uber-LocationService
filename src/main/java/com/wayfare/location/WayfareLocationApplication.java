package com.wayfare.location;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class WayfareLocationApplication {

	public static void main(String[] args) {
		SpringApplication.run(WayfareLocationApplication.class, args);
	}

}
