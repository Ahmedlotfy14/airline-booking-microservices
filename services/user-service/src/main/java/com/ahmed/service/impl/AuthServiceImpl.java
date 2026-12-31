package com.ahmed.service.impl;

import com.ahmed.config.JwtProvider;
import com.ahmed.enums.UserRole;
import com.ahmed.mapper.UserMapper;
import com.ahmed.model.User;
import com.ahmed.payload.dto.UserDTO;
import com.ahmed.payload.response.AuthResponse;
import com.ahmed.repository.UserRepository;
import com.ahmed.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CustomUserDetailsService customUserDetailsService;


    @Override
    public AuthResponse login(String email, String password) throws Exception {

        Authentication authentication = authenticate(email, password);
        User user = userRepository.findByEmail(email);
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        String jwt = jwtProvider.generateToken(authentication, user.getId());
        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setUser(UserMapper.toDto(user));
        authResponse.setTitle("welcome back");
        authResponse.setMessage("login successfully");
        return authResponse;



    }

    @Override
    public AuthResponse signup(UserDTO req) throws Exception {
        User existingUser = userRepository.findByEmail(req.getEmail());
        if (existingUser != null) {
            throw new Exception("email already exists");
        }
        if (req.getRole() == UserRole.ROLE_SYSTEM_ADMIN) {
            throw new Exception("role not allowed");
        }

        User user = User.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(req.getRole())
                .phone(req.getPhone())
                .fullName(req.getFullName())
                .lastLogin(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        User savedUser = userRepository.save(user);

        Authentication authentication = new UsernamePasswordAuthenticationToken
                (savedUser.getEmail(), savedUser.getPassword());
        String jwt = jwtProvider.generateToken(authentication, savedUser.getId());
        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setUser(UserMapper.toDto(savedUser));
        authResponse.setTitle("welcome");
        authResponse.setMessage("user signed up successfully");
        return authResponse;
    }


    private Authentication authenticate(String email, String password) throws Exception {

        UserDetails user = customUserDetailsService.loadUserByUsername(email);
        if(!passwordEncoder.matches(password , user.getPassword())){
            throw new Exception("wrong password");
        }
        return new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
    }

}