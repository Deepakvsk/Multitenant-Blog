package com.example.multitenant.repository;

import com.example.multitenant.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailAndTenant(String email, String tenant);
    boolean existsByEmailAndTenant(String email, String tenant);
}
