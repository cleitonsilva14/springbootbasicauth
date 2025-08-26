package br.com.springbootbasicauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/blog")
public class BlogController {
    

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Public endpint";
    }
    
    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Admin endpint";
    }
    

    @GetMapping("/user")
    public String userEndpoint() {
        return "User endpint";
    }
    


}
