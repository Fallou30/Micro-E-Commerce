package com.ecommerce.microvente;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MicroventeApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroventeApplication.class, args);
	}

}
