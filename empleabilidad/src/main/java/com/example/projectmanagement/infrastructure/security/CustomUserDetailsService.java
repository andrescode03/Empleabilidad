package com.example.projectmanagement.infrastructure.security;

import com.example.projectmanagement.adapters.outbound.persistence.entity.UserEntity;
import com.example.projectmanagement.adapters.outbound.persistence.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserJpaRepository userJpaRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userJpaRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        return new SecurityUserDetails(
                user.getId(),
                user.getUsername(),
                user.getPassword(),
                new ArrayList<>());
    }
}
