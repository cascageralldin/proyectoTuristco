package com.turismo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = { "com.turismo" })
public class TuristicoReservaApplication {

	public static void main(String[] args) {
		SpringApplication.run(TuristicoReservaApplication.class, args);
	}

}
