package com.wap.springbootSecurity.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

    @RequestMapping("/")
    public String greet(){
        return "Hello!! Welcome to Spring Boot Security";
    }


}
