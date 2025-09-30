package com.nomanmaniyar.todo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController     
@RequestMapping("/api/v1")
public class ApiController {

    @GetMapping("/getAppName")
    public String getMethodName(@RequestParam String param) {
        return  "My Todo Application " + param + "!";
    }
    
}
