package com.bms.service;
import com.bms.dto.*;
import com.bms.exception.BadRequestException;
import com.bms.model.*;
import com.bms.repository.UserRepository;
import com.bms.security.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtils jwt;

    public AuthResponse login(AuthRequest req) {
        var auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email, req.password));
        UserDetailsImpl u = (UserDetailsImpl) auth.getPrincipal();
        User user = userRepo.findByEmail(u.getUsername()).orElseThrow();
        return AuthResponse.builder().token(jwt.generate(auth))
            .name(user.getName()).email(user.getEmail()).role(user.getRole().name()).build();
    }

    public AuthResponse register(RegisterRequest req) {
        if (userRepo.existsByEmail(req.email)) throw new BadRequestException("Email already registered");
        User user = User.builder().name(req.name).email(req.email)
            .password(encoder.encode(req.password)).role(Role.USER).active(true).build();
        userRepo.save(user);
        var auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email, req.password));
        return AuthResponse.builder().token(jwt.generate(auth))
            .name(user.getName()).email(user.getEmail()).role(user.getRole().name()).build();
    }
}
