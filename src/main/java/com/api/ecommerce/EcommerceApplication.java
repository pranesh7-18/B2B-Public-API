/*
--------------------------------------------------------------------------------------------------------------------------------------------------------
														  Project: B2B Public API                                         1/10/2025 ___ 7/10/2025
														  Author : Pranesh S
														  Email  : praneshyou@gmail.com
														  Phone  : +91 82489264
--------------------------------------------------------------------------------------------------------------------------------------------------------
 */
package com.api.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class EcommerceApplication {

	public static void main(String[] args) {
		
		//set variables to use in application.properties
		Dotenv dotenv = Dotenv.load();
		System.setProperty("SERVER_PORT",dotenv.get("SERVER_PORT"));
		System.setProperty("DB_URL",dotenv.get("DB_URL"));
		System.setProperty("DB_USERNAME",dotenv.get("DB_USERNAME"));
		System.setProperty("DB_PASSWORD",dotenv.get("DB_PASSWORD"));
		System.setProperty("SECRET_KEY",dotenv.get("SECRET_KEY"));

		//after loading environment variables start the app ,if started earlier it cause exception since variables has no values
		SpringApplication.run(EcommerceApplication.class, args);
	}

}
/*
--------------------------------------------------------------------------------------------------------------------------------------------------------
														  Copyright (c) 2025 Pranesh S.
														  All rights reserved.
 -------------------------------------------------------------------------------------------------------------------------------------------------------
 */

