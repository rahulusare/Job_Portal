package com.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "applications", uniqueConstraints = @UniqueConstraint(columnNames = {"job_id", "seeker_id"}))
@Getter @Setter
public class Application {
    public enum Status { APPLIED, SHORTLISTED, REJECTED, HIRED }
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false) private Job job;
    @ManyToOne(optional = false) private User seeker;
    @Column(length = 3000) private String resume;
    @Enumerated(EnumType.STRING) @Column(length = 20) private Status status = Status.APPLIED;
    private LocalDateTime appliedAt = LocalDateTime.now();
}
