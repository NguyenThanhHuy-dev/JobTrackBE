package com.example.jobtrackerbe.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "job_applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="company_name",nullable = false,length = 100)
    private String companyName;

    @Column(name = "position", nullable = false,length = 100)
    private String position;

    @Column(name = "job_url",columnDefinition = "TEXT")
    private String jobUrl;

    @Column(name="applied_data",nullable = false)
    private LocalDate appliedDate;

    @Column(name="notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name="updatedAt")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="status_id", nullable = false)
    private ApplicationStatus status;

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }


}
