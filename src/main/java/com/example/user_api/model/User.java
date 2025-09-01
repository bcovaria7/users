package com.example.user_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id; // UUID as String

    private String name;

    @Column(unique = true)
    private String email;

    private String password; // hashed

    private Instant created;
    private Instant modified;
    private Instant lastLogin;

    @Column(length = 2000)
    private String token;

    private boolean isActive;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @Builder.Default
    private List<Phone> phones = new ArrayList<>();

}
