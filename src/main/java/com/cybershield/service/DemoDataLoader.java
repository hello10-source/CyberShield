package com.cybershield.service;

import com.cybershield.model.*;
import com.cybershield.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DemoDataLoader implements CommandLineRunner {
    private final AppUserRepository users;
    private final SecurityEventRepository events;
    private final SecurityAlertRepository alerts;
    private final PasswordEncoder encoder;

    public DemoDataLoader(AppUserRepository users, SecurityEventRepository events,
                          SecurityAlertRepository alerts, PasswordEncoder encoder) {
        this.users=users; this.events=events; this.alerts=alerts; this.encoder=encoder;
    }

    @Override public void run(String... args) {
        if (!users.existsByEmail("admin@cybershield.local")) {
            users.save(new AppUser("admin@cybershield.local", encoder.encode("Admin@123"),
                    "CyberShield Administrator", "ADMIN"));
        }
        if (!users.existsByEmail("analyst@cybershield.local")) {
            users.save(new AppUser("analyst@cybershield.local", encoder.encode("Analyst@123"),
                    "Security Analyst", "USER"));
        }
        if (events.count() == 0) {
            events.save(new SecurityEvent("SUCCESSFUL_LOGIN","j.smith","192.168.1.20","LOW","NORMAL","User signed in successfully."));
            events.save(new SecurityEvent("FAILED_LOGIN","m.jones","10.0.0.15","MEDIUM","FLAGGED","Repeated incorrect password."));
            events.save(new SecurityEvent("UNAUTHORIZED_ACCESS","unknown","172.16.0.5","CRITICAL","FLAGGED","Attempt to access a restricted resource."));
            events.save(new SecurityEvent("SUSPICIOUS_ACTIVITY","a.patel","203.0.113.42","HIGH","FLAGGED","Unusual access pattern in demo data."));
            events.save(new SecurityEvent("SUCCESSFUL_LOGIN","r.khan","192.168.1.25","LOW","NORMAL","User signed in successfully."));
            alerts.save(new SecurityAlert("Unauthorized access attempt","CRITICAL","172.16.0.5","OPEN","Restricted resource access was denied."));
            alerts.save(new SecurityAlert("Repeated failed login attempts","HIGH","10.0.0.15","OPEN","Multiple incorrect passwords detected."));
            alerts.save(new SecurityAlert("Unusual access pattern","HIGH","203.0.113.42","INVESTIGATING","Pattern flagged for analyst review."));
        }
    }
}
