# CyberShield — 90-second presentation script

Good morning. My project is **CyberShield: Intelligent Cybersecurity Monitoring and Threat Detection System**.

The problem we are addressing is that organizations generate many security events, and suspicious activity can be difficult to identify manually.

CyberShield is a web-based demonstration platform where an administrator or analyst can view security events, detect suspicious patterns, and manage alerts.

The frontend is built using JSP, HTML, CSS and JavaScript. Spring MVC handles web requests. Jakarta Servlets are used through a filter to check whether a user has an active session. The service layer contains the detection rules. Spring Data JPA with Hibernate connects Java entities to the MySQL database.

The application records events such as successful login, failed login, suspicious activity and unauthorized access. For the demonstration, if repeated failed login events occur for the same username within ten minutes, the system flags the activity and generates an alert. Unauthorized access is classified as critical.

The dashboard displays event counts, severity levels, open alerts and recent activity. An analyst can inspect alerts and mark them resolved.

This is a rule-based academic prototype using synthetic data. It demonstrates the complete flow from the user interface to the backend, detection logic and database.

Thank you.
