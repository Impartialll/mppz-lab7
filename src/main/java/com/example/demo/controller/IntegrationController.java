package com.example.demo.controller;

import com.example.demo.service.ExternalApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IntegrationController {

    @Autowired
    private ExternalApiService externalApiService;

    @GetMapping("/test/token")
    public String testToken() {
        return "Отриманий токен: " + externalApiService.getAccessToken();
    }

    @GetMapping("/test/resource")
    public String testResource() {
        return "Відповідь захищеного ресурсу: " + externalApiService.getProtectedResource();
    }

    @GetMapping("/test/circuit")
    public String testCircuitBreaker() {
        return "Відповідь Endpoint 3: " + externalApiService.callUnstableEndpoint();
    }
}