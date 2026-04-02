package com.code.jordan.controlles;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    
     //root url
    @GetMapping("/order")
    public String order(@RequestParam String item){

        return "your order  world"+ item+ "ds";
    }
}
