package com.santacruz.user.application.port;

import com.santacruz.user.domain.model.User;

import java.util.Optional;

public interface UserRepositoryPort {
    User save(User user);
    Optional<User> findByEmail(String email);
    Optional<User> findByToken(String token);
}
