package com.example.user_api.service;

import com.example.user_api.dto.*;
import com.example.user_api.exception.EmailAlreadyExistsException;
import com.example.user_api.model.*;
import com.example.user_api.repository.*;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.validation.email}")
    private String emailRegex;

    @Value("${app.validation.password}")
    private String passwordRegex;

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.expiration-ms}")
    private long jwtExpirationMs;

    public RegisterResponse register(RegisterRequest req) {
        // validar email único
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email exists");
        }

        // validar formato email
        if (!Pattern.matches(emailRegex, req.getEmail())) {
            throw new IllegalArgumentException("Formato de correo inválido");
        }

        // validar formato password
        if (!Pattern.matches(passwordRegex, req.getPassword())) {
            throw new IllegalArgumentException("Formato de contraseña inválido");
        }

        Instant now = Instant.now();

        // generar ID y token
        String id = UUID.randomUUID().toString();
        Key key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        String token = Jwts.builder()
                .setSubject(req.getEmail())
                .claim("userId", id)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

        // map phones
        List<Phone> phones = req.getPhones().stream()
                .map(p -> Phone.builder()
                        .number(p.getNumber())
                        .citycode(p.getCitycode())
                        .contrycode(p.getContrycode())
                        .build())
                .collect(Collectors.toList());

        // crear user
        User user = User.builder()
                .id(id)
                .name(req.getName())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .created(now)
                .modified(now)
                .lastLogin(now)
                .token(token)
                .isActive(true)
                .phones(phones)
                .build();

        userRepository.save(user);

        // response
        return RegisterResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .created(user.getCreated())
                .modified(user.getModified())
                .lastLogin(user.getLastLogin())
                .token(user.getToken())
                .isActive(user.isActive())
                .phones(req.getPhones())
                .build();
    }
}

