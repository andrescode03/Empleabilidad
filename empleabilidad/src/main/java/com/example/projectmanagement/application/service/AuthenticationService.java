package com.example.projectmanagement.application.service;

import com.example.projectmanagement.adapters.outbound.persistence.entity.UserEntity;
import com.example.projectmanagement.adapters.outbound.persistence.repository.UserJpaRepository;
import com.example.projectmanagement.domain.User;
import com.example.projectmanagement.domain.exception.BusinessRuleViolationException;
import com.example.projectmanagement.ports.inbound.RegisterUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthenticationService implements RegisterUserUseCase {

    private final UserJpaRepository userJpaRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public User register(String username, String email, String password) {
        if (userJpaRepository.findByUsername(username).isPresent()) {
            throw new BusinessRuleViolationException("Username already exists");
        }
        if (userJpaRepository.findByEmail(email).isPresent()) {
            throw new BusinessRuleViolationException("Email already exists");
        }

        UserEntity userEntity = new UserEntity(
                UUID.randomUUID(),
                username,
                email,
                passwordEncoder.encode(password));

        UserEntity saved = userJpaRepository.save(userEntity);

        return new User(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail(),
                saved.getPassword());
    }
}
