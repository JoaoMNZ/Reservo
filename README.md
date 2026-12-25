# Reservo

Reservo is an appointment scheduling platform for independent beauty professionals. A professional shares a booking link so clients can choose a service and reserve a time without creating an account or waiting for a reply.

**Status — Planning.** The first release will deliver a REST API. The backend is not yet available to run.

## What the API will handle

- Calculate available times from service duration, working hours, blocked periods and existing appointments.
- Prevent overlapping bookings even when two clients submit requests simultaneously.
- Let clients manage one appointment through a private link under the professional’s cancellation and rescheduling policies.

## Technical direction

The planned backend is a modular monolith using Java 21, Spring Boot and PostgreSQL. An Angular web client will follow in a later phase.

## Documentation

| Document | What you’ll find |
| --- | --- |
| [Product](docs/product.md) | Who uses Reservo and how a booking works |
| [Requirements](docs/requirements.md) | Business rules, acceptance examples and open decisions |
| [Architecture](docs/architecture.md) | Feature boundaries, data consistency and access control |
| [Roadmap](docs/roadmap.md) | Release priorities and future possibilities |
| [Contributing](CONTRIBUTING.md) | How to propose, implement and review changes |

## Getting started

### Prerequisites

- JDK 21
- Git

### Clone the repository

```bash
git clone https://github.com/JoaoMNZ/reservo.git
cd reservo/backend
```

### Build and test

Windows (PowerShell):

```powershell
.\mvnw.cmd clean verify
```

Linux and macOS:

```bash
./mvnw clean verify
```

### Run the application

Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

Linux and macOS:

```bash
./mvnw spring-boot:run
```

The application starts at http://localhost:8080 by default.

## License

Reservo is available under the [MIT License](LICENSE).
