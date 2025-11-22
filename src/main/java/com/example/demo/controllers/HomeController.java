package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @Value("${TMP_NAME:world}")
    private String name;


    @GetMapping("/")
    public String home(){
        return String.format("Hello, %s.", name);
    }
}
