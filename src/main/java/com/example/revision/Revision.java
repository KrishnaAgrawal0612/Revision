package com.example.revision;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class Revision {
    @GetMapping("/")
    public String hii(){
        return "Welcome to Revision";
    }
    @GetMapping("/home")
    public String home(){
        return "This is Home Page";
    }
    @GetMapping("/payment")
    public String payment(){
        return "This is payment Page";
    }
    @GetMapping("/profile")
    public String profile(){
        return "Your Profile will be  visible soon...";
    }
}

