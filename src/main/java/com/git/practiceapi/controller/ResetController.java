package com.git.practiceapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api/reset")
public class ResetController {
    
    @GetMapping ("/fist")
    public String first() {
        return "First reset";
    }

    @GetMapping ("/second")
    public String second() {
        return "Second reset";
    }

    @GetMapping("/wrong")
    public String wrong() {
        return "This endpoint should not be here";
    }

}
