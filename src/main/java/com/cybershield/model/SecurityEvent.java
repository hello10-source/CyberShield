package com.cybershield.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "security_events")
public class SecurityEvent {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private String eventType;
    @Column(nullable=false) private String username;
    @Column(nullable=false) private String sourceIp;
    @Column(nullable=false) private String severity;
    @Column(nullable=false) private String status;
    @Column(length=1000) private String description;
    @Column(nullable=false) private LocalDateTime eventTime = LocalDateTime.now();

    public SecurityEvent() {}
    public SecurityEvent(String eventType, String username, String sourceIp, String severity, String status, String description) {
        this.eventType=eventType; this.username=username; this.sourceIp=sourceIp;
        this.severity=severity; this.status=status; this.description=description;
        this.eventTime=LocalDateTime.now();
    }
    public Long getId(){return id;}
    public String getEventType(){return eventType;}
    public void setEventType(String v){eventType=v;}
    public String getUsername(){return username;}
    public void setUsername(String v){username=v;}
    public String getSourceIp(){return sourceIp;}
    public void setSourceIp(String v){sourceIp=v;}
    public String getSeverity(){return severity;}
    public void setSeverity(String v){severity=v;}
    public String getStatus(){return status;}
    public void setStatus(String v){status=v;}
    public String getDescription(){return description;}
    public void setDescription(String v){description=v;}
    public LocalDateTime getEventTime(){return eventTime;}
    public void setEventTime(LocalDateTime v){eventTime=v;}
}
