# Initial architecture

This document describes the planned design. The [requirements](requirements.md) define the behavior the implementation must preserve.

## System boundaries

Reservo uses a monorepo. The P0 backend lives in `backend/` and runs as a single Spring Boot application backed by PostgreSQL. The planned Angular client will live in `frontend/` and use the same HTTP API.

The backend is a modular monolith organized by feature. One deployment keeps local development simple and lets booking changes share a database transaction.

## Technology choices

| Concern | Choice |
| --- | --- |
| Runtime and build | Java 21 and Maven |
| HTTP and validation | Spring MVC and Bean Validation |
| Authentication and authorization | Spring Security |
| Persistence | Spring Data JPA, Hibernate and PostgreSQL |
| Automated testing | JUnit, Mockito and AssertJ |

## Proposed feature boundaries

These responsibilities guide package organization. Introduce packages as features are implemented.

| Feature | Responsibility | Requirements |
| --- | --- | --- |
| Identity and profiles | Professional accounts, ownership and public profile data | R01 |
| Services | Catalog, duration, pricing and activation | R02 |
| Availability | Recurring periods, blocks, candidate times and schedule conflicts | R03, R04, R09 |
| Booking policies | Client permissions and notice periods | R07 |
| Appointments | Reservations, contact data, private access and appointment changes | R05, R06, R08, R10 |

## Booking consistency

Availability is a snapshot. Two clients can see the same free interval before either submits a request.

1. Resolve the professional and active service. Derive the end time from the service duration on the server.
2. Check the full interval against working hours, blocks and existing reservations.
3. Protect the reservation against competing writes until the transaction commits.
4. Confirm only after the booking commits. Report a conflict if another request secured the interval first.

A unique constraint on professional and start time alone would allow overlapping reservations with different starts. The database strategy remains open. Evaluate a PostgreSQL exclusion constraint or coordinated locking when implementing R05. Verify the chosen approach with concurrent integration tests against PostgreSQL.

Rescheduling needs one transaction so a failed move leaves the original booking intact. Schedule edits and new reservations must also coordinate to avoid creating conflicts after the professional reviews a proposed change.

## Access boundaries

- Public requests expose profile data, active services and available starting times.
- Authenticated professional operations check ownership of each private resource.
- Private links grant access to one appointment. Treat the token as a secret and enforce booking policies on every change.
- Keep client contact information and private links out of public responses and application logs.

## Decisions to record later

Choose the authentication mechanism, private link lifecycle, database migration tooling and concurrency strategy when relevant. Record significant decisions and their trade-offs in `docs/decisions/`. Update this overview when the design changes.
