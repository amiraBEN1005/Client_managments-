package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

 @RestController
public class HomeController {
   
    @GetMapping("/") //what to show in the first page 

    public String home() {
        return "Hello, Amira! Your app is running 🎉";
    }
}
