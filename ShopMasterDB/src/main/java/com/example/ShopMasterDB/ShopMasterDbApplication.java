package com.example.ShopMasterDB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ShopMasterDbApplication {
	public static void main(String[] args) {
			SpringApplication.run(ShopMasterDbApplication.class, args);
	}

}
