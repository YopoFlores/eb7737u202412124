# ElectroMove Charging Platform

## Overview

ElectroMove Charging Platform is a RESTful API built on the foundations of Domain-Driven Design (DDD).
It manages the query of charging stations and the registration of charging sessions with energy reservation
for ElectroMove, a network of charging stations with storage batteries and a single connector per station.

## Authorship

- Author: Juan Diego Flores Rios
- Repository: https://github.com/<your-github-user>/electromove-charging-platform

## Tech Stack

- Language: Java 27
- Framework: Spring Boot 4.2.0
- Database: MySQL 8+ (schema `electromove_charging_os`, created automatically)
- Persistence: Spring Data JPA / Hibernate with Snake Case and Pluralized Table Physical Naming Strategy
- API Standards: RFC 9457 Problem Details, localized in English (en, en-US) and Spanish (es, es-PE)
- Documentation: SpringDoc OpenAPI (Swagger UI)
- Build Tool: Maven 3.9+

## Project Structure

```
src/main/java/com/electromove/charging/platform/u202412124/
├── charging/  # Charging context (ChargingStation, ChargingSession, ChargingSessionCreatedEvent)
└── shared/    # Shared module (Domain base aggregate, Energy, Result type, ProblemDetail, i18n)
```

The `charging` bounded context follows a 4-layer structure: domain, application, infrastructure and interfaces.

## API Surface

- `GET /api/v1/charging-stations`: Retrieves all charging stations with their calculated station status (200 OK).
- `POST /api/v1/charging-sessions`: Registers a PENDING charging session and reserves the requested energy (201 Created).

Swagger UI: http://localhost:8080/swagger-ui/index.html

## Business Rules Summary

- A station is AVAILABLE when its available energy is greater than zero and its connector is free.
- A session is rejected with 400 (invalid data), 404 (station not found), 409 (station unavailable or concurrent
  modification), 422 (different energy unit) or 422 (insufficient energy). Rejected sessions are not persisted.
- The `ChargingSessionCreatedEvent` is handled synchronously in the same transaction: it is idempotent, subtracts
  the energy and assigns the active session. Optimistic locking prevents double reservations.

## Running the application

```
mvn clean spring-boot:run
```

Environment variables (optional): `DATABASE_URL`, `DATABASE_PORT`, `DATABASE_NAME`, `DATABASE_USER`,
`DATABASE_PASSWORD`, `PORT`.
