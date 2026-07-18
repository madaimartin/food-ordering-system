package com.mindtechapps.foodorderingsystem.domain.user.service;

import com.mindtechapps.foodorderingsystem.domain.user.dto.AuthResponse;
import com.mindtechapps.foodorderingsystem.domain.user.dto.LoginRequest;
import com.mindtechapps.foodorderingsystem.domain.user.dto.UserRegisterRequest;
import com.mindtechapps.foodorderingsystem.domain.user.enums.Role;
import com.mindtechapps.foodorderingsystem.domain.user.exception.UserAlreadyExistsException;
import com.mindtechapps.foodorderingsystem.domain.user.exception.UserNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.user.model.User;
import com.mindtechapps.foodorderingsystem.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("user.not.found"));
    }

    public AuthResponse login(LoginRequest request) {

        User user = findByUsername(request.username());

        if (!passwordEncoder.matches(
                request.password(),
                user.getPassword())) {

            throw new BadCredentialsException("Invalid credentials");
        }

        // TODO: token generation is not implemented yet
        return new AuthResponse(
                null,
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    public User registerUser(UserRegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        if (userRepository.existsByEmail(request.email())) {
            throw new UserAlreadyExistsException("Email already exists");
        }

        User user = User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .email(request.email())
                .registrationDate(LocalDateTime.now())
                .role(Role.valueOf(request.role()))
                .build();

        return userRepository.save(user);
    }

}
