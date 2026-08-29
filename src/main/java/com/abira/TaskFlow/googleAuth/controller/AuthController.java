package com.abira.TaskFlow.googleAuth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @GetMapping("/")
    public String home() {

        return "Welcome to TaskFlow website";
    }
}
