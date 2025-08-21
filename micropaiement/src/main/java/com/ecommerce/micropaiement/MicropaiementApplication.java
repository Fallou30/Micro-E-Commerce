package com.ecommerce.micropaiement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MicropaiementApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicropaiementApplication.class, args);
	}

}
