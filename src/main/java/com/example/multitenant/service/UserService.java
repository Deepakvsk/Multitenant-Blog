package com.example.multitenant.service;

import com.example.multitenant.dto.AuthRequest;
import com.example.multitenant.dto.RegisterUserRequest;
import com.example.multitenant.entity.User;
import com.example.multitenant.multitenant.TenantContext;
import com.example.multitenant.repository.UserRepository;
import com.example.multitenant.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired private UserRepository userRepository;
    @Autowired private JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public User register(RegisterUserRequest req) {
        String tenant = TenantContext.getCurrentTenant();
        if (tenant == null) throw new RuntimeException("No tenant in context");
        if(userRepository.existsByEmailAndTenant(req.email(), tenant))
            throw new RuntimeException("User exists");

        User user = User.builder()
                .name(req.name())
                .email(req.email())
                .password(encoder.encode(req.password()))
                .role("ROLE_ADMIN")
                .tenant(tenant)
                .build();
        return userRepository.save(user);
    }

    public String login(AuthRequest req) {
        String tenant = TenantContext.getCurrentTenant();
        if (tenant == null) throw new RuntimeException("No tenant in context");

        var optional = userRepository.findByEmailAndTenant(req.email(), tenant);
        if(optional.isEmpty()) throw new RuntimeException("Invalid credentials");

        User user = optional.get();
        if(!encoder.matches(req.password(), user.getPassword())) throw new RuntimeException("Invalid credentials");

        return jwtUtil.generateToken(user.getEmail(), user.getTenant(), user.getRole());
    }
}
