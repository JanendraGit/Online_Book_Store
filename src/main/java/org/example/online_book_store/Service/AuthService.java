package org.example.online_book_store.Service;

import lombok.RequiredArgsConstructor;
import org.example.online_book_store.DTO.auth.AuthResponse;
import org.example.online_book_store.DTO.auth.LoginRequest;
import org.example.online_book_store.DTO.auth.RegisterRequest;
import org.example.online_book_store.Exception.UserException;
import org.example.online_book_store.Repository.UserRepository;
import org.example.online_book_store.config.JwtUtil;
import org.example.online_book_store.model.Role;
import org.example.online_book_store.model.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserException("Email is already in use.");
        }

        var user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ROLE_REGISTERED); // Default role for new users

        userRepository.save(user);

        var jwtToken = jwtUtil.generateToken(user);
        return AuthResponse.builder().token(jwtToken).build();
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        // If the above line doesn't throw an exception, the user is authenticated
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserException("User not found after authentication"));

        var jwtToken = jwtUtil.generateToken(user);
        return AuthResponse.builder().token(jwtToken).build();
    }
}
