# JobTrack

A job application tracker built with Spring Boot, Thymeleaf, and PostgreSQL.

## Features
- Add, view, edit, and delete job applications
- Track status: Wishlist, Applied, Interview, Offer, Rejected

## Tech stack
Java 17, Spring Boot, Spring Data JPA, Thymeleaf, PostgreSQL, Maven

## Run locally
1. Install JDK 17 and PostgreSQL, and create a database named `jobtrack`.
2. Set the environment variable `DB_PASSWORD` to your PostgreSQL password.
3. Run `./mvnw spring-boot:run` (or run `JobtrackApplication` in IntelliJ).
4. Open http://localhost:8080

## Roadmap
- [ ] User registration and login
- [ ] Each user sees only their own applications
- [ ] Tests, stats dashboard, deployment