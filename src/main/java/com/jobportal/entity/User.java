package com.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "users") @Getter @Setter
public class User {
    public enum Role { SEEKER, POSTER }
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String name;
    @Column(unique = true, nullable = false) private String email;
    private String password;
    @Enumerated(EnumType.STRING) @Column(length = 20) private Role role;
}
