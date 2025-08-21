package com.ecommerce.micropanier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MicropanierApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicropanierApplication.class, args);
	}

}
