package com.hireai.recuiter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.hireai.recuiter", "com.hireai.chatbot"})
public class HireAiRecuiterApplication {

	public static void main(String[] args) {
		SpringApplication.run(HireAiRecuiterApplication.class, args);
	}

}
