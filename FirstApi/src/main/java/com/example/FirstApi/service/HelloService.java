package com.example.FirstApi.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String greeting() {
        return "Hello Springboot";
    }

    public String aboutme() {
        return "Springboot Course";
    }

    public String lecture() {
        return "Welcome to lecture 1";
    }
}
