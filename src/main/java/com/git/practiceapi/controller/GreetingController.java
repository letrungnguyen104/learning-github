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

	@GetMapping ("/ping")
    public String ping() {
        return "Pong (updated)";
    }

	@GetMapping ("/health-check")
	public String deepHealthCheck() {
		return "Deep health check updated directly on main (Dev B)";
	}

}
