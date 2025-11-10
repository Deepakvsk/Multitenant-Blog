package com.example.multitenant.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password; // hashed
    private String role; // e.g. ROLE_ADMIN, ROLE_USER

    private String tenant; // store tenant name (subdomain) - String for simplicity
}
