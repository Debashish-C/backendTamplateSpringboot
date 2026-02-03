package com.debashishsahu.backendTamplateSpringboot.controller;

import com.debashishsahu.backendTamplateSpringboot.dto.ApiResponse;
import com.debashishsahu.backendTamplateSpringboot.dto.UserRequestDTO;
import com.debashishsahu.backendTamplateSpringboot.dto.UserResponseDTO;
import com.debashishsahu.backendTamplateSpringboot.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDTO>> createUser(
            @RequestBody UserRequestDTO request) {
        log.info("The create user method in user controller called...🙂");

        UserResponseDTO response = userService.createUser(request);
        log.info("This is the response from the user Service" + response);


        return ResponseEntity.ok(
                new ApiResponse<>(true, "User created", response)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDTO>> getUser(@PathVariable Long id) {
        log.info("The get user method called");

        UserResponseDTO response = userService.getUser(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "User fetched", response)
        );
    }
}
