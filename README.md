# Reservo

Reservo is an appointment scheduling platform for independent beauty professionals. The planned workflow lets a professional share a booking link so clients can choose a service and reserve a time without creating an account or waiting for a reply.

**Status — In development.** The Spring Boot backend runs locally with PostgreSQL 17. The booking endpoints are still planned. Testcontainers provides an isolated database for tests. Docker Compose runs the persistent database for local development.

## Getting started

Install Git, JDK 21 and Docker with the Compose plugin. Start Docker before running either the tests or the application.

```bash
git clone https://github.com/JoaoMNZ/reservo.git
cd reservo
```

### Build and test

Testcontainers starts an isolated PostgreSQL 17 instance for the integration tests. You can run them immediately after cloning, without a local `.env` file or a running Compose service.

**Windows (PowerShell)**

```powershell
cd backend
.\mvnw.cmd clean verify
cd ..
```

**Linux, macOS or Git Bash**

```bash
cd backend
./mvnw clean verify
cd ..
```

### Start the development database

Copy the example file once. If you already have a local `.env`, keep it.

**Windows (PowerShell)**

```powershell
Copy-Item .env.example .env
```

**Linux, macOS or Git Bash**

```bash
cp .env.example .env
```

Set a nonempty `POSTGRES_PASSWORD` in `.env` before starting PostgreSQL. Keep this file out of Git.

| Variable | Purpose | Default |
| --- | --- | --- |
| `POSTGRES_DB` | Development database name | `reservo` |
| `POSTGRES_USER` | Initial PostgreSQL user | `reservo` |
| `POSTGRES_PASSWORD` | Local database password | Required |
| `POSTGRES_PORT` | Port on the host machine | `5432` |

If port 5432 is already in use, choose another `POSTGRES_PORT`.

```bash
docker compose up -d
```

### Run the backend

Start the application from `backend/` so Spring Boot can find `../.env`.

**Windows (PowerShell)**

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

**Linux, macOS or Git Bash**

```bash
cd backend
./mvnw spring-boot:run
```

The server listens at [http://localhost:8080](http://localhost:8080) by default.

### Stop local services

Press Ctrl+C to stop Spring Boot. From `backend/`, return to the repository root and stop PostgreSQL.

```bash
cd ..
docker compose stop
```

## Architecture and roadmap

The backend uses Java 21, Spring Boot, Spring Data JPA and PostgreSQL. Flyway manages versioned SQL migrations. Hibernate validates entity mappings against the schema at startup. The planned architecture is a modular monolith, with an Angular client in a later phase.

The first API release will let professionals publish services and working hours. Clients will see times that fit the selected service and manage bookings through private links. The API will prevent overlapping reservations even when requests arrive simultaneously.

## Documentation

| Document | What you’ll find |
| --- | --- |
| [Product](docs/product.md) | Who uses Reservo and how a booking works |
| [Requirements](docs/requirements.md) | Business rules, acceptance examples and open decisions |
| [Architecture](docs/architecture.md) | Feature boundaries, data consistency and access control |
| [Roadmap](docs/roadmap.md) | Release priorities and future possibilities |
| [Contributing](CONTRIBUTING.md) | Branch names, commits and pull requests |

## License

Reservo is available under the [MIT License](LICENSE).
