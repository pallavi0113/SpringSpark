package com.springspark.SpringSpark;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "Hello world";
    }
    @PostMapping("/hello")
    public String helloPost(@RequestBody String name){
        return "Hello" + name + "!";
    }

}
