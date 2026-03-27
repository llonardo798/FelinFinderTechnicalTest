package com.xpertgroup.cat.application.usecase;

import com.xpertgroup.cat.domain.model.User;
import com.xpertgroup.cat.domain.port.out.UserRepositoryPort;
import com.xpertgroup.cat.infrastructure.security.JwtTokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthUseCaseImplTest {

    @Mock
    private UserRepositoryPort userRepositoryPort;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private JwtTokenProvider tokenProvider;

    @InjectMocks
    private AuthUseCaseImpl authUseCase;

    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .password("password")
                .build();
    }

    @Test
    void register_ShouldSaveUser() {
        when(userRepositoryPort.existsByUsername("testuser")).thenReturn(false);
        when(userRepositoryPort.existsByEmail("test@example.com")).thenReturn(false);
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        when(userRepositoryPort.save(any(User.class))).thenReturn(user);

        User result = authUseCase.register(user);

        assertNotNull(result);
        assertEquals("encodedPassword", user.getPassword());
        verify(userRepositoryPort, times(1)).save(user);
    }

    @Test
    void register_ShouldThrowException_WhenUsernameExists() {
        when(userRepositoryPort.existsByUsername("testuser")).thenReturn(true);

        assertThrows(RuntimeException.class, () -> authUseCase.register(user));
        verify(userRepositoryPort, never()).save(any(User.class));
    }

    @Test
    void login_ShouldReturnToken() {
        Authentication auth = mock(Authentication.class);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(auth);
        when(tokenProvider.generateToken(auth)).thenReturn("jwt-token");

        String token = authUseCase.login("testuser", "password");

        assertEquals("jwt-token", token);
    }
}
