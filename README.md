# JobTrack

**Live demo:** https://jobtrack-u8lu.onrender.com

A multi-user job application tracker built with Spring Boot, Thymeleaf, and PostgreSQL.

**Live demo:** <your .onrender.com link>

Note: this runs on free hosting, so the first load can take about a minute while the app wakes up. The demo database may be removed after January 17, 2027.

## Features
- Register and log in with BCrypt-hashed passwords (Spring Security)
- Add, edit, and delete job applications with input validation
- Each user sees only their own applications
- Stats page with a count per status
- Automated tests run on every push (GitHub Actions)

## Tech stack
Java 17, Spring Boot, Spring Security, Spring Data JPA, Thymeleaf, PostgreSQL, JUnit 5, Mockito, H2 (tests), Maven, Docker, GitHub Actions, Render

## Screenshots
![Applications](screenshots/applications.png)
![Stats](screenshots/stats.png)

## How it works
Browser -> Controller -> Repository -> PostgreSQL. Controllers look up the logged-in user and only read or change that user's rows, so users cannot see each other's data.

## Run locally
1. Install JDK 17 and PostgreSQL, and create a database named `jobtrack`.
2. Set the environment variable `DB_PASSWORD` to your PostgreSQL password.
3. Run `./mvnw spring-boot:run`, or run `JobtrackApplication` in IntelliJ.
4. Open http://localhost:8080

## Run tests
Run `./mvnw verify`. Tests use an in-memory H2 database, so no setup is needed.

## Possible next steps
- Search and filter applications
- Follow-up reminders by email
- CSV export
- REST API with JSON endpoints