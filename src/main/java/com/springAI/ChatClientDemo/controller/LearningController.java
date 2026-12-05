package com.springAI.ChatClientDemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LearningController {
    @GetMapping("/")
    public String get(){
        return "Hello from Ci/Cd pipeline .........";
    }
}
