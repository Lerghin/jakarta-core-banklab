package com.banklab.service;

import com.banklab.entity.User;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;
import java.util.UUID;
@ApplicationScoped
public interface UserService {
    User registerUser(String username, String password);

    Optional<User> findByUsername(String username);

    Optional<User> findById(UUID id);

}
