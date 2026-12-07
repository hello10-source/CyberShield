package com.cybershield.controller;

import com.cybershield.repository.*;
import com.cybershield.model.*;
import com.cybershield.service.ThreatDetectionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
public class DashboardController {
    private final SecurityEventRepository events;
    private final SecurityAlertRepository alerts;
    private final AppUserRepository users;
    private final ThreatDetectionService detector;

    public DashboardController(SecurityEventRepository events, SecurityAlertRepository alerts,
                               AppUserRepository users, ThreatDetectionService detector) {
        this.events=events; this.alerts=alerts; this.users=users; this.detector=detector;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        model.addAttribute("totalEvents",events.count());
        model.addAttribute("critical",events.countBySeverity("CRITICAL"));
        model.addAttribute("high",events.countBySeverity("HIGH"));
        model.addAttribute("openAlerts",alerts.countByStatus("OPEN"));
        model.addAttribute("activeUsers",users.count());
        model.addAttribute("recentEvents",events.findTop12ByOrderByEventTimeDesc());
        model.addAttribute("recentAlerts",alerts.findTop20ByOrderByCreatedAtDesc());
        model.addAttribute("failedLogins",events.countByEventTypeAndEventTimeAfter("FAILED_LOGIN",LocalDateTime.now().minusDays(1)));
        return "dashboard";
    }

    @GetMapping("/events") public String eventPage(Model model) {
        model.addAttribute("events",events.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC,"eventTime")));
        return "events";
    }

    @GetMapping("/alerts") public String alertPage(Model model) {
        model.addAttribute("alerts",alerts.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC,"createdAt")));
        return "alerts";
    }

    @PostMapping("/alerts/{id}/resolve")
    public String resolve(@PathVariable Long id) {
        alerts.findById(id).ifPresent(a -> { a.setStatus("RESOLVED"); alerts.save(a); });
        return "redirect:/alerts";
    }

    @PostMapping("/demo/event")
    public String createDemoEvent(@RequestParam String eventType, @RequestParam String username,
                                  @RequestParam String sourceIp, @RequestParam String description) {
        detector.recordEvent(eventType,username,sourceIp,description);
        return "redirect:/events";
    }

    @GetMapping("/users") public String userPage(Model model) {
        model.addAttribute("users",users.findAll());
        return "users";
    }
}
