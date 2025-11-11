# Session Start Hook

This hook runs automatically when a Claude Code session starts.

## Environment Check

Check the following:
- Java version (should be 17)
- Maven availability
- PostgreSQL connection (if configured)
- Project structure

## Project Info

This is a Spring Boot 3.2.5 application with:
- **Backend**: Java 17, Spring Boot, JPA, Spring Security
- **Frontend**: Vue.js (Vite) in `src/frontend/`
- **Database**: PostgreSQL
- **Build Tool**: Maven

## Available Maven Profiles

- `backend` (default): Backend only
- `produccion-jar`: Build with frontend included
- `generar-typescript`: Generate TypeScript interfaces from Java DTOs

## Useful Commands

- Run backend: `./mvnw spring-boot:run`
- Run tests: `./mvnw test`
- Generate TypeScript: `./mvnw process-classes -P generar-typescript`
- Build with frontend: `./mvnw clean package -P produccion-jar`
- Frontend dev (in src/frontend): `npm run dev`

Remember: The project uses JWT authentication and has API documentation available via SpringDoc OpenAPI.
