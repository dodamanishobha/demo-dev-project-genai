package com.edureka.demo_dev_project_genai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class DemoDevProjectGenaiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoDevProjectGenaiApplication.class, args);
	}
	
	@GetMapping("/hello")
	public String hello() {
		return String.format("<h1> Hello There !!! Welcome to my projet <h1>");
	}

}
