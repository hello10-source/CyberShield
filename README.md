# CyberShield — Intelligent Cybersecurity Monitoring & Threat Detection

A Java web application demonstrating a small Security Operations Center (SOC) dashboard. It records synthetic security events, applies simple rule-based threat detection, creates alerts, and lets an analyst review and resolve them.

> **Academic demo only.** This is not a production SIEM, intrusion detection system, or security product. Use synthetic/test data only. IP addresses in seeded records are illustrative.

## Technology stack
- Java 17
- Spring Boot 3.3.5 / Spring MVC
- Jakarta Servlets (`@WebFilter`)
- JSP + JSTL, HTML, CSS, JavaScript, Chart.js
- Spring Data JPA / Hibernate
- MySQL 8+
- Maven
- Git / GitHub

## Features
- Login, registration, logout; BCrypt password hashing
- Role field for accounts (ADMIN / USER)
- Dashboard with event, severity, alert and user metrics
- Security event log
- Rule-based detection: repeated failed logins for the same account within 10 minutes are flagged; unauthorized access is critical
- Alert creation and resolution
- Synthetic event form for live demonstration
- User directory
- Health endpoint at `/health`

## Demo credentials
- Email: `admin@cybershield.local`
- Password: `Admin@123`

A second seeded account is `analyst@cybershield.local` / `Analyst@123`.

Change these credentials before any deployment. This demo's access-control model is intentionally simple and must be strengthened before production use.

## Requirements
1. JDK 17
2. Maven 3.8+
3. MySQL Server 8+
4. IntelliJ IDEA or Eclipse
5. Git

## Run locally (recommended)
1. Start MySQL.
2. Open `src/main/resources/application.properties`.
3. Set `spring.datasource.username` and `spring.datasource.password` to your local MySQL credentials. The configured URL creates `cybershield_db` automatically if your MySQL user has permission.
4. From the project root, run:

   ```bash
   mvn clean spring-boot:run
   ```

5. Open `http://localhost:8080`
6. Sign in with the demo admin credentials above.

Spring Boot creates/updates the tables on first start (`spring.jpa.hibernate.ddl-auto=update`) and inserts demo accounts, events and alerts.

## Build a WAR
```bash
mvn clean package
```
Output: `target/cybershield.war`. The WAR is configured for a Jakarta Servlet 6 / Tomcat 10.1 compatible environment.

## Demo script (5–7 minutes)
1. Sign in using the admin account.
2. Explain the dashboard counters and sample events.
3. Open **Security Events** and record five `Failed login` events for the same username and IP.
4. Explain that after the threshold is crossed, the rule flags the activity and creates an alert.
5. Open **Threat Alerts** and resolve the alert.
6. Open **User Directory** and show the accounts.
7. Explain the architecture: JSP UI → Spring MVC controller → service / detection rule → JPA repository → MySQL.

## Detection rule
The demo checks how many `FAILED_LOGIN` events for the same username occurred in the preceding 10 minutes. Once the prior count is at least four, the next failed login is marked HIGH and flagged. Unauthorized access events are marked CRITICAL. This is a transparent teaching rule, not a trained ML model.

## Important limitations / improvements
- Add CSRF protection, robust authorization, rate limiting and secure session configuration before production use.
- Add pagination and input validation for larger datasets.
- Replace demo rules with validated detection logic and a documented dataset.
- Add unit/integration tests and CI workflow.
- Configure production secrets outside source control.
- The registration endpoint creates USER accounts only. Admin privileges must not be self-assigned.
- The UI loads Chart.js and Google Fonts from public CDNs; an internet connection is needed for those visual assets.

## Repository setup
```bash
git init
git add .
git commit -m "Initial CyberShield project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/cybershield.git
git push -u origin main
```
