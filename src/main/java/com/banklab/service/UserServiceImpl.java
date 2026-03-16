package com.banklab.service;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.banklab.entity.User;
import com.banklab.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;
/// Para que Payara lo pueda inyectar en otros lados
@ApplicationScoped
public class UserServiceImpl  implements UserService {
    @Inject
    private UserRepository userRepository;

    @Override
    public User registerUser(String username, String password) {
      String passwordHash =BCrypt.withDefaults().hashToString(12, password.toCharArray());
      User newUSer = new User(null, username, passwordHash, "ACTIVE", null);

      userRepository.save(newUSer);
      return newUSer;
    }

    @Override
    public Optional<User> findByUsername(String username) {

        return userRepository.findByUsername(username);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return userRepository.findById(id);
    }
}
