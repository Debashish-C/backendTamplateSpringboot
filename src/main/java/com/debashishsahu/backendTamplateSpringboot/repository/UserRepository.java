package com.debashishsahu.backendTamplateSpringboot.repository;

import com.debashishsahu.backendTamplateSpringboot.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}
