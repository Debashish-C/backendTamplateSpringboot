package com.debashishsahu.backendTamplateSpringboot.service;

import com.debashishsahu.backendTamplateSpringboot.dto.UserRequestDTO;
import com.debashishsahu.backendTamplateSpringboot.dto.UserResponseDTO;
import com.debashishsahu.backendTamplateSpringboot.entity.User;
import com.debashishsahu.backendTamplateSpringboot.exception.ResourceNotFoundException;
import com.debashishsahu.backendTamplateSpringboot.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO createUser(UserRequestDTO request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        User saved = userRepository.save(user);
        log.info("The saved user is ", saved);

        UserResponseDTO response = new UserResponseDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());

        log.info("Response is " , response);
        return response;
    }

    public UserResponseDTO getUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserResponseDTO response = new UserResponseDTO();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }
}
