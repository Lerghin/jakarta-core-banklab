package com.banklab.repository;

import com.banklab.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    void save(User user);
    Optional<User> findByUsername(String username);
    Optional<User> findById(UUID id);






}
