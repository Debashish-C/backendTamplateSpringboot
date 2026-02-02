package com.debashishsahu.backendTamplateSpringboot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.debashishsahu.backendTamplateSpringboot.dto.ApiResponse;
import com.debashishsahu.backendTamplateSpringboot.exception.ResourceNotFoundException;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public ApiResponse<Map<String,String>> healthCheck() {
        Map<String, String> data = new HashMap<>();
        data.put("status", "up");


        return new ApiResponse<>(true, "Service is Running...", data);

    }


    @GetMapping("/error-test")
    public ApiResponse<String> errorTest() {
        throw new ResourceNotFoundException("This Resource Does not Exist!!");
    }
}
