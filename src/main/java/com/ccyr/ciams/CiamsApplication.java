package com.ccyr.ciams;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing 
public class CiamsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CiamsApplication.class, args);
	}

}
