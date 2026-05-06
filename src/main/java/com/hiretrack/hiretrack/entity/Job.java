package com.hiretrack.hiretrack.entity;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String jobType;

    @Column(length = 2000)
    private String description;

    @ManyToOne
    @JoinColumn(name = "employer_id", nullable = false)
    private User employer;
}
