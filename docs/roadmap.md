# Reservo roadmap

P0 defines the first release. P1 and P2 describe priorities that can change as the project evolves. GitHub milestones and issues track committed work.

## P0 — Core API

Target date **March 1, 2027**.

Deliver the [booking and management requirements](requirements.md) through a tested REST API. A professional should be able to publish a service and availability, accept a booking, and manage a later change. A client should be able to complete the flow without an account.

The release should include reproducible local setup instructions and automated tests for business rules, private access, persistence, concurrent bookings and failed rescheduling.

## P1 — Web access and deployment

| Outcome | Candidate work |
| --- | --- |
| Clients and professionals can use Reservo in a browser | Build an Angular booking flow and dashboard, including a button that opens a WhatsApp conversation. |
| Contributors can reproduce the environment | Add database migrations, Docker Compose, Testcontainers and automated checks in GitHub Actions. |
| Developers can explore and operate the API | Publish OpenAPI documentation, deploy on Linux and add operational logs and basic monitoring. |
| Clients can retrieve links and receive reminders | Evaluate email delivery and scheduled reminders, including how to collect an email address. |

Bring individual tools into P0 when they solve an immediate problem. Before a public pilot, review anonymous booking abuse, rate limits, private link handling and the risks of unverified contact information.

## P2 — Options driven by observed needs

- If inaccurate numbers disrupt appointments, evaluate phone verification. Consider automated WhatsApp messages separately.
- If notification failures delay bookings, evaluate asynchronous delivery, retries and duplicate handling.
- If availability queries slow down, measure database and application performance before considering caching.
- If working days develop unusable gaps, explore how to recommend start times that reduce fragmentation.
- If other professions need different scheduling rules, test those needs against the existing model before adding industry-specific behavior.

## Ideas without a target release

Buffer time, payments, waiting lists, client accounts, multi-professional businesses and separate services remain uncommitted. Promote an idea when its benefit justifies the added complexity.
