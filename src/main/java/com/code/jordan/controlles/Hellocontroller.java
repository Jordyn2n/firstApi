package com.code.jordan.controlles;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hellocontroller {
    //root url
    @GetMapping("/")
    public String hello(){
        return "Spingboot world";
    }
}
