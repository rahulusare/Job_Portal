package com.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "jobs") @Getter @Setter
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String companyName;
    private String title;
    private String location;
    @Column(length = 5000) private String description;
    private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(optional = false) private User postedBy;
}
