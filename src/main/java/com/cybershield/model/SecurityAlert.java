package com.cybershield.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "security_alerts")
public class SecurityAlert {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private String title;
    @Column(nullable=false) private String severity;
    @Column(nullable=false) private String sourceIp;
    @Column(nullable=false) private String status;
    @Column(length=1000) private String details;
    @Column(nullable=false) private LocalDateTime createdAt = LocalDateTime.now();

    public SecurityAlert() {}
    public SecurityAlert(String title, String severity, String sourceIp, String status, String details) {
        this.title=title; this.severity=severity; this.sourceIp=sourceIp;
        this.status=status; this.details=details; this.createdAt=LocalDateTime.now();
    }
    public Long getId(){return id;}
    public String getTitle(){return title;}
    public String getSeverity(){return severity;}
    public String getSourceIp(){return sourceIp;}
    public String getStatus(){return status;}
    public void setStatus(String v){status=v;}
    public String getDetails(){return details;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
