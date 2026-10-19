package com.inquizi.RazorpayProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class RazorpayProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(RazorpayProjectApplication.class, args);
	}

}
