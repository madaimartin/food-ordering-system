package com.mindtechapps.foodorderingsystem.domain.user;

import com.mindtechapps.foodorderingsystem.domain.user.dto.AuthResponse;
import com.mindtechapps.foodorderingsystem.domain.user.dto.LoginRequest;
import com.mindtechapps.foodorderingsystem.domain.user.dto.UserRegisterRequest;
import com.mindtechapps.foodorderingsystem.domain.user.enums.Role;
import com.mindtechapps.foodorderingsystem.domain.user.exception.UserAlreadyExistsException;
import com.mindtechapps.foodorderingsystem.domain.user.exception.UserNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.user.model.User;
import com.mindtechapps.foodorderingsystem.domain.user.repository.UserRepository;
import com.mindtechapps.foodorderingsystem.domain.user.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void findAll_returnsAllUsers() {
        User user1 = User.builder().id(1L).build();
        User user2 = User.builder().id(2L).build();

        when(userRepository.findAll()).thenReturn(List.of(user1, user2));

        List<User> result = userService.findAll();

        assertEquals(2, result.size());
        verify(userRepository).findAll();
    }

    @Test
    void findById_existingId_returnsUser() {
        User user = User.builder()
                .id(1L)
                .username("martin")
                .build();

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.findById(1L);

        assertEquals(1L, result.getId());
        assertEquals("martin", result.getUsername());
    }

    @Test
    void findById_nonExistingId_throwsException() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,
                () -> userService.findById(1L));
    }

    @Test
    void findByUsername_existingUsername_returnsUser() {
        User user = User.builder()
                .username("martin")
                .build();

        when(userRepository.findByUsername("martin"))
                .thenReturn(Optional.of(user));

        User result = userService.findByUsername("martin");

        assertEquals("martin", result.getUsername());
    }

    @Test
    void findByUsername_nonExistingUsername_throwsException() {
        when(userRepository.findByUsername("martin"))
                .thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class,
                () -> userService.findByUsername("martin"));
    }

    @Test
    void login_validCredentials_returnsAuthResponse() {

        LoginRequest request = new LoginRequest(
                "martin",
                "password"
        );

        User user = User.builder()
                .id(1L)
                .username("martin")
                .password("encoded-password")
                .email("martin@example.com")
                .role(Role.ROLE_CUSTOMER)
                .build();

        when(userRepository.findByUsername("martin"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "password",
                "encoded-password"))
                .thenReturn(true);

        AuthResponse response = userService.login(request);

        assertEquals(1L, response.id());
        assertEquals("martin", response.username());
        assertEquals("martin@example.com", response.email());
        assertEquals("ROLE_CUSTOMER", response.role());
    }

    @Test
    void login_invalidPassword_throwsException() {

        LoginRequest request = new LoginRequest(
                "martin",
                "wrong-password"
        );

        User user = User.builder()
                .username("martin")
                .password("encoded-password")
                .build();

        when(userRepository.findByUsername("martin"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "wrong-password",
                "encoded-password"))
                .thenReturn(false);

        assertThrows(
                BadCredentialsException.class,
                () -> userService.login(request)
        );
    }

    @Test
    void registerUser_newUser_savesEncodedPassword() {

        UserRegisterRequest request = new UserRegisterRequest(
                "martin",
                "password",
                "martin@example.com",
                "ROLE_CUSTOMER"
        );

        when(userRepository.existsByUsername("martin"))
                .thenReturn(false);

        when(userRepository.existsByEmail("martin@example.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("password"))
                .thenReturn("encoded-password");

        userService.registerUser(request);

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        verify(userRepository).save(captor.capture());

        User saved = captor.getValue();

        assertEquals("martin", saved.getUsername());
        assertEquals("encoded-password", saved.getPassword());
        assertEquals("martin@example.com", saved.getEmail());
        assertEquals(Role.ROLE_CUSTOMER, saved.getRole());
        assertNotNull(saved.getRegistrationDate());
    }

    @Test
    void registerUser_existingUsername_throwsException() {

        UserRegisterRequest request = new UserRegisterRequest(
                "martin",
                "password",
                "martin@example.com",
                "ROLE_CUSTOMER"
        );

        when(userRepository.existsByUsername("martin"))
                .thenReturn(true);

        assertThrows(
                UserAlreadyExistsException.class,
                () -> userService.registerUser(request)
        );
    }

    @Test
    void registerUser_existingEmail_throwsException() {

        UserRegisterRequest request = new UserRegisterRequest(
                "martin",
                "password",
                "martin@example.com",
                "CUSTOMER"
        );

        when(userRepository.existsByUsername("martin"))
                .thenReturn(false);

        when(userRepository.existsByEmail("martin@example.com"))
                .thenReturn(true);

        assertThrows(
                UserAlreadyExistsException.class,
                () -> userService.registerUser(request)
        );
    }
}
