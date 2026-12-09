package com.git.practiceapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api")
public class GreetingController {

	@GetMapping ("/hello")
	public String hello() {
		return "Hello v2 - Team Git Practice (Changed After Review)";
	}

	@GetMapping ("/bye")
	public String bye() {
		return "Goodbye from feature/bye-endpoint";
	}

	@GetMapping ("/eat")
	public String eat() {
		return "Eating from feature/test-lab";
	}
	
	@GetMapping("/ping")
    public String ping() {
        return "pong";
    }

}
