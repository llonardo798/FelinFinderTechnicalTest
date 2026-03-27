package com.xpertgroup.cat.application.usecase;

import com.xpertgroup.cat.domain.exception.UserAlreadyExistsException;
import com.xpertgroup.cat.domain.exception.UserCreationException;
import com.xpertgroup.cat.domain.model.User;
import com.xpertgroup.cat.domain.port.in.AuthUseCase;
import com.xpertgroup.cat.domain.port.out.UserRepositoryPort;
import com.xpertgroup.cat.infrastructure.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthUseCaseImpl implements AuthUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    @Override
    public User register(User user) {
        if (userRepositoryPort.existsByUsername(user.getUsername()) || userRepositoryPort.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException(null);
        }
        
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            return userRepositoryPort.save(user);
        } catch (Exception e) {
            throw new UserCreationException(null);
        }
    }

    @Override
    public String login(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        return tokenProvider.generateToken(authentication);
    }
}
