package com.example.poc_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class TestController {

    @GetMapping("/")
    public String defaultString() {
        return "default string";
    }
    @GetMapping("/test")
    public String getTestString() {
         return "test string";
    }
}
