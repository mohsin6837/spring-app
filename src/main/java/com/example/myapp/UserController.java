package com.example.myapp;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/v1")
public class UserController {

    @GetMapping("/{name}")
    public String getMethodName(@PathVariable String name) {
        return "Hello " + name;
    }
    
}
