# CyberShield architecture

```text
Browser
  |
  v
JSP / HTML / CSS / JavaScript
  |
  v
Jakarta Servlet Filter (session check)
  |
  v
Spring MVC Controllers
  |
  v
Service Layer (authentication + detection rules)
  |
  v
Spring Data JPA Repositories / Hibernate
  |
  v
MySQL Database
```

## Main entities
- `AppUser`: account identity, BCrypt password hash and role.
- `SecurityEvent`: event type, user, source IP, severity, status, description and timestamp.
- `SecurityAlert`: alert title, severity, source IP, status and details.

## Detection workflow
1. Analyst submits a synthetic event from the Security Events page.
2. `DashboardController` receives the form request.
3. `ThreatDetectionService` evaluates the event type and recent failed-login count.
4. `SecurityEventRepository` persists the event using JPA.
5. If flagged, `SecurityAlertRepository` persists an alert.
6. JSP page displays the resulting event / alert from MySQL.
