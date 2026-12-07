package com.cybershield.service;

import com.cybershield.model.SecurityAlert;
import com.cybershield.model.SecurityEvent;
import com.cybershield.repository.SecurityAlertRepository;
import com.cybershield.repository.SecurityEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class ThreatDetectionService {
    private final SecurityEventRepository events;
    private final SecurityAlertRepository alerts;
    public ThreatDetectionService(SecurityEventRepository events, SecurityAlertRepository alerts) {
        this.events=events; this.alerts=alerts;
    }

    @Transactional
    public SecurityEvent recordEvent(String type, String username, String ip, String description) {
        String severity = "LOW";
        String status = "NORMAL";
        if ("FAILED_LOGIN".equals(type)) {
            long failures = events.countByUsernameAndEventTypeAndEventTimeAfter(
                    username, "FAILED_LOGIN", LocalDateTime.now().minusMinutes(10));
            if (failures >= 4) {
                severity = "HIGH";
                status = "FLAGGED";
            } else if (failures >= 2) {
                severity = "MEDIUM";
                status = "FLAGGED";
            }
        } else if ("UNAUTHORIZED_ACCESS".equals(type)) {
            severity = "CRITICAL";
            status = "FLAGGED";
        } else if ("SUSPICIOUS_ACTIVITY".equals(type)) {
            severity = "HIGH";
            status = "FLAGGED";
        }

        SecurityEvent event = events.save(new SecurityEvent(type, username, ip, severity, status, description));
        if ("FLAGGED".equals(status)) {
            alerts.save(new SecurityAlert(
                    "Detected: " + type.replace('_',' '), severity, ip, "OPEN",
                    description + " | Account: " + username));
        }
        return event;
    }
}
