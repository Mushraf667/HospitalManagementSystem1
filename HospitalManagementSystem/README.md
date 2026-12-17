# Smart Hospital Appointment & Patient Management System

Project based on the supplied brief. Stack: Java 21, Spring Boot 3.4.2, Spring Web, Spring Data JPA, MySQL, Maven, HTML, CSS and JavaScript.

## Run
1. Install JDK 21 and MySQL.
2. Set MySQL credentials with the `DB_USERNAME` and `DB_PASSWORD` environment variables, or edit `src/main/resources/application.properties`. The defaults are `root` with a blank password.
3. Run from the project root: `mvn spring-boot:run`.
4. Open `frontend/index.html` using VS Code Live Server.
5. Backend: `http://localhost:8080`.

## API endpoints
CRUD endpoints are provided for `/api/departments`, `/api/doctors`, `/api/patients`, `/api/appointments`, `/api/medical-records` and `/api/payments`.

## Important
This is a learning starter, not a production hospital system. It provides the six data modules and basic UI flows. Authentication, role-based authorization, full validation/business rules, explicit JPA relationship mappings, audit logs, privacy safeguards and complete role-specific dashboards still need to be implemented before real-world use. Do not use real patient data or expose this starter publicly.
