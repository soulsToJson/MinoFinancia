package com.minofinancia.service;

import com.minofinancia.dto.SignUpRequest;
import com.minofinancia.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User registerUser(SignUpRequest signUpRequest);

    List<User> findAll();

    Optional<User> findById(Long id);

    User updateUser(Long id, User user);

    void deleteById(Long id);
}
