# Reservo

Reservo lets independent beauty professionals accept appointments while they work. A barber can share one booking link with clients instead of interrupting a haircut to answer messages about available times.

## Who uses Reservo?

**Professionals** publish their services, set their working hours and decide when clients can change a booking. They can also enter appointments made by phone or in person, keeping all reservations on one schedule.

**Clients** follow a professional’s link, choose a service and book an available time without creating an account. They can see the terms before booking and use a private link to manage their appointment.

## A typical booking

A barber offers a 30-minute haircut and a 60-minute haircut with a beard trim. Another appointment starts at 10:00. A client looking at 09:30 can book the haircut alone. The longer service would run into the next appointment, so Reservo leaves that start time out of its results.

Once the client books, Reservo confirms the appointment automatically. If the barber later needs to close that morning, Reservo identifies the affected bookings so the barber can contact those clients directly.

## First release

P0 delivers the scheduling workflow through a REST API. Each professional manages one independent schedule. Clients reach the professional through a shared link. The professional’s private calendar and other clients’ information stay private.

The first release excludes professional discovery, multi-employee businesses, client accounts, payments and automated messaging. The web interface is planned for P1.

## Related documents

- [Requirements](requirements.md) defines expected behavior and unresolved product decisions.
- [Architecture](architecture.md) describes the backend design.
- [Roadmap](roadmap.md) outlines release priorities and future options.
