package com.git.practiceapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api")
public class GreetingController {

	//api: /hello
	@GetMapping ("/hello")
	public String hello() {
		return "Hello v2 - Team Git Practice (Changed After Review)";
	}

	//api: /bye
	@GetMapping ("/bye")
	public String bye() {
		return "Goodbye from feature/bye-endpoint";
	}

	//api: /ping
	@GetMapping ("/ping")
    public String ping() {
        return "Pong (updated)";
    }

	//api: /health-check
	@GetMapping ("/health-check")
	public String deepHealthCheck() {
		return "Deep health check v2 from feature branch";
	}

}
