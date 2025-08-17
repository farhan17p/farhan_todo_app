package com.codewithfarhan.farhan_todo_app;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @RequestMapping("/hello")
    public String greeting() {
        return "hello lol Farhan hahaha";
    }
}
