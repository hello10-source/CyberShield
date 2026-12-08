package com.cybershield.controller;

import com.cybershield.repository.AppUserRepository;
import com.cybershield.repository.SecurityAlertRepository;
import com.cybershield.repository.SecurityEventRepository;
import com.cybershield.service.ThreatDetectionService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

/** Supplies dashboard data and handles event and alert actions. */
@Controller
public class DashboardController {

    private final SecurityEventRepository eventRepository;
    private final SecurityAlertRepository alertRepository;
    private final AppUserRepository userRepository;
    private final ThreatDetectionService threatDetectionService;

    public DashboardController(SecurityEventRepository eventRepository,
                               SecurityAlertRepository alertRepository,
                               AppUserRepository userRepository,
                               ThreatDetectionService threatDetectionService) {
        this.eventRepository = eventRepository;
        this.alertRepository = alertRepository;
        this.userRepository = userRepository;
        this.threatDetectionService = threatDetectionService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        model.addAttribute("totalEvents", eventRepository.count());
        model.addAttribute("critical", eventRepository.countBySeverity("CRITICAL"));
        model.addAttribute("high", eventRepository.countBySeverity("HIGH"));
        model.addAttribute("openAlerts", alertRepository.countByStatus("OPEN"));
        model.addAttribute("activeUsers", userRepository.count());
        model.addAttribute("recentEvents", eventRepository.findTop12ByOrderByEventTimeDesc());
        model.addAttribute("recentAlerts", alertRepository.findTop20ByOrderByCreatedAtDesc());
        model.addAttribute("failedLogins", eventRepository.countByEventTypeAndEventTimeAfter(
                "FAILED_LOGIN", LocalDateTime.now().minusDays(1)));
        return "dashboard";
    }

    @GetMapping("/events")
    public String showEvents(Model model) {
        model.addAttribute("events", eventRepository.findAll(
                Sort.by(Sort.Direction.DESC, "eventTime")));
        return "events";
    }

    @GetMapping("/alerts")
    public String showAlerts(Model model) {
        model.addAttribute("alerts", alertRepository.findAll(
                Sort.by(Sort.Direction.DESC, "createdAt")));
        return "alerts";
    }

    @PostMapping("/alerts/{id}/resolve")
    public String resolveAlert(@PathVariable Long id) {
        alertRepository.findById(id).ifPresent(alert -> {
            alert.setStatus("RESOLVED");
            alertRepository.save(alert);
        });
        return "redirect:/alerts";
    }

    @PostMapping("/demo/event")
    public String recordDemoEvent(@RequestParam String eventType,
                                  @RequestParam String username,
                                  @RequestParam String sourceIp,
                                  @RequestParam String description) {
        threatDetectionService.recordEvent(eventType, username, sourceIp, description);
        return "redirect:/events";
    }

    @GetMapping("/users")
    public String showUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }
}
